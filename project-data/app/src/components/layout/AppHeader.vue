<script setup lang="ts">
/**
 * Component: AppHeader
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Composable consumption (useDevice)
 * - Component composition (ThemeToggle)
 * - Pinia store usage (notification demo button)
 * - Responsive rendering with v-if based on reactive state
 */
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faSearch, faBars, faUser } from '@fortawesome/free-solid-svg-icons'
import { useDevice } from '@/composables/useDevice'
import { useNotificationStore } from '@/stores/notifications'
import { useFormStore } from '@/stores/form'
import ThemeToggle from '@/components/ui/ThemeToggle.vue'

const { isMobile } = useDevice()
const notifications = useNotificationStore()
const formStore = useFormStore()

function showProgress() {
  notifications.add({
    type: 'info',
    title: 'Form progress',
    message: `${formStore.progress}% completed`,
  })
}
</script>

<template>
  <header class="app-header">
    <div class="app-header__brand">
      <div class="app-header__logo-wrapper">
        <span class="app-header__logo-text">V</span>
      </div>
      <div v-if="isMobile" class="app-header__info">
        <strong class="app-header__name">YOUR COMPANY NAME</strong>
        <span class="app-header__description">Your Company Description</span>
      </div>
    </div>

    <!-- Progress indicator -->
    <div v-if="!isMobile" class="app-header__progress" @click="showProgress">
      <div class="app-header__progress-bar">
        <div class="app-header__progress-fill" :style="{ width: `${formStore.progress}%` }" />
      </div>
      <span class="app-header__progress-label">{{ formStore.progress }}%</span>
    </div>

    <nav class="app-header__actions">
      <ThemeToggle />
      <button class="app-header__icon-btn" aria-label="Search">
        <FontAwesomeIcon :icon="faSearch" />
      </button>
      <button class="app-header__icon-btn" aria-label="Menu">
        <FontAwesomeIcon :icon="isMobile ? faBars : faUser" />
      </button>
    </nav>
  </header>
</template>

<style scoped>
.app-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: var(--spacing-md);
  margin-bottom: var(--spacing-md);
  background: var(--color-surface);
  border-bottom: 1px solid var(--color-border);
  border-radius: 0 0 var(--radius-lg) var(--radius-lg);
}

.app-header__brand {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
}

.app-header__logo-wrapper {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, var(--color-primary), var(--color-accent));
  border-radius: var(--radius-lg);
  flex-shrink: 0;
}

.app-header__logo-text {
  color: white;
  font-size: var(--font-size-xl);
  font-weight: 800;
}

.app-header__name {
  display: block;
  font-size: var(--font-size-sm);
}

.app-header__description {
  display: block;
  font-size: var(--font-size-xs);
  color: var(--color-text-muted);
}

.app-header__progress {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  cursor: pointer;
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius);
  transition: background var(--transition);
}

.app-header__progress:hover {
  background: var(--color-bg-alt);
}

.app-header__progress-bar {
  width: 120px;
  height: 6px;
  background: var(--color-bg-alt);
  border-radius: var(--radius-pill);
  overflow: hidden;
}

.app-header__progress-fill {
  height: 100%;
  background: linear-gradient(90deg, var(--color-primary), var(--color-accent));
  border-radius: var(--radius-pill);
  transition: width var(--transition-slow);
}

.app-header__progress-label {
  font-size: var(--font-size-sm);
  font-weight: 600;
  color: var(--color-primary);
  min-width: 36px;
}

.app-header__actions {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.app-header__icon-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  border: 1px solid var(--color-border);
  border-radius: var(--radius-full);
  background: var(--color-surface);
  color: var(--color-text);
  font-size: var(--font-size-base);
  transition: all var(--transition);
}

.app-header__icon-btn:hover {
  border-color: var(--color-primary);
  color: var(--color-primary);
}
</style>
