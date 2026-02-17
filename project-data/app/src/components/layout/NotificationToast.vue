<script setup lang="ts">
/**
 * Component: NotificationToast
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Teleport: Renders notifications outside the component tree,
 *   directly into <body>, avoiding CSS stacking context issues.
 * - TransitionGroup: Animates list additions and removals with
 *   CSS classes (notification-enter-active, notification-leave-active).
 * - Pinia store consumption with storeToRefs() for reactive destructuring.
 */
import { storeToRefs } from 'pinia'
import { useNotificationStore } from '@/stores/notifications'

const store = useNotificationStore()

// storeToRefs() preserves reactivity when destructuring store state.
// Without it, `items` would lose its reactive connection to the store.
const { items } = storeToRefs(store)

const iconMap: Record<string, string> = {
  success: '✓',
  error: '✕',
  warning: '⚠',
  info: 'ℹ',
}
</script>

<template>
  <!-- Teleport renders this subtree as a direct child of <body> -->
  <Teleport to="body">
    <div class="notification-container" aria-live="polite">
      <!-- TransitionGroup animates each notification in/out -->
      <TransitionGroup name="notification">
        <div
          v-for="notification in items"
          :key="notification.id"
          :class="['notification', `notification--${notification.type}`]"
          role="alert"
        >
          <span class="notification__icon">{{ iconMap[notification.type] }}</span>
          <div class="notification__content">
            <strong class="notification__title">{{ notification.title }}</strong>
            <p v-if="notification.message" class="notification__message">
              {{ notification.message }}
            </p>
          </div>
          <button
            class="notification__close"
            aria-label="Dismiss"
            @click="store.remove(notification.id)"
          >
            ✕
          </button>
        </div>
      </TransitionGroup>
    </div>
  </Teleport>
</template>

<style scoped>
.notification-container {
  position: fixed;
  top: var(--spacing-lg);
  right: var(--spacing-lg);
  z-index: 9999;
  display: flex;
  flex-direction: column;
  gap: var(--spacing-sm);
  max-width: 380px;
  width: 100%;
}

.notification {
  display: flex;
  align-items: flex-start;
  gap: var(--spacing-sm);
  padding: var(--spacing-md);
  border-radius: var(--radius-lg);
  background: var(--color-surface);
  border-left: 4px solid;
  box-shadow: var(--shadow-lg);
}

.notification--success {
  border-color: var(--color-success);
}
.notification--error {
  border-color: var(--color-danger);
}
.notification--warning {
  border-color: var(--color-warning);
}
.notification--info {
  border-color: var(--color-info);
}

.notification__icon {
  font-size: var(--font-size-lg);
  line-height: 1;
  flex-shrink: 0;
}

.notification--success .notification__icon {
  color: var(--color-success);
}
.notification--error .notification__icon {
  color: var(--color-danger);
}
.notification--warning .notification__icon {
  color: var(--color-warning);
}
.notification--info .notification__icon {
  color: var(--color-info);
}

.notification__content {
  flex: 1;
  min-width: 0;
}

.notification__title {
  font-size: var(--font-size-sm);
}

.notification__message {
  font-size: var(--font-size-xs);
  color: var(--color-text-muted);
  margin-top: var(--spacing-xs);
}

.notification__close {
  background: none;
  border: none;
  color: var(--color-text-muted);
  font-size: var(--font-size-sm);
  padding: 2px;
  line-height: 1;
}

.notification__close:hover {
  color: var(--color-text);
}
</style>
