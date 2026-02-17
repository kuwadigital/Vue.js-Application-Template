<script setup lang="ts">
/**
 * Component: ThemeToggle
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Pinia store usage in components
 * - Reactive store state driving UI
 * - CSS transitions synced with Vue state
 */
import { useThemeStore } from '@/stores/theme'

const themeStore = useThemeStore()
</script>

<template>
  <button
    class="theme-toggle"
    :aria-label="themeStore.isDark ? 'Switch to light mode' : 'Switch to dark mode'"
    :title="themeStore.isDark ? 'Light mode' : 'Dark mode'"
    @click="themeStore.toggle()"
  >
    <Transition name="theme-icon" mode="out-in">
      <span v-if="themeStore.isDark" key="dark" class="theme-toggle__icon">☀️</span>
      <span v-else key="light" class="theme-toggle__icon">🌙</span>
    </Transition>
  </button>
</template>

<style scoped>
.theme-toggle {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  border: 1px solid var(--color-border);
  border-radius: var(--radius-full);
  background: var(--color-surface);
  transition: all var(--transition);
}

.theme-toggle:hover {
  border-color: var(--color-primary);
  box-shadow: var(--shadow-glow);
}

.theme-toggle__icon {
  font-size: 1.2rem;
  line-height: 1;
}

.theme-icon-enter-active,
.theme-icon-leave-active {
  transition: all 0.2s ease;
}

.theme-icon-enter-from {
  opacity: 0;
  transform: rotate(-90deg) scale(0.5);
}

.theme-icon-leave-to {
  opacity: 0;
  transform: rotate(90deg) scale(0.5);
}
</style>
