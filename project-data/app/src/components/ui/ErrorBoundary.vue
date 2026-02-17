<script setup lang="ts">
import { ref, onErrorCaptured } from 'vue'

/**
 * Component: ErrorBoundary
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - onErrorCaptured(): Lifecycle hook that catches errors from
 *   any descendant component. Returning false prevents the error
 *   from propagating further up the tree.
 * - Slot-based composition: Wraps child content with error protection.
 * - Graceful degradation: Shows a fallback UI instead of crashing.
 */

const error = ref<Error | null>(null)

onErrorCaptured((err: Error) => {
  error.value = err
  // Return false to stop the error from propagating
  return false
})

function retry() {
  error.value = null
}
</script>

<template>
  <div v-if="error" class="error-boundary">
    <div class="error-boundary__content">
      <span class="error-boundary__icon">⚠️</span>
      <h3 class="error-boundary__title">Something went wrong</h3>
      <p class="error-boundary__message">{{ error.message }}</p>
      <button class="error-boundary__btn" @click="retry">Try Again</button>
    </div>
  </div>

  <!-- Default slot: renders children when no error -->
  <slot v-else />
</template>

<style scoped>
.error-boundary {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 200px;
  padding: var(--spacing-xl);
}

.error-boundary__content {
  text-align: center;
  max-width: 400px;
}

.error-boundary__icon {
  font-size: 3rem;
}

.error-boundary__title {
  margin: var(--spacing-md) 0 var(--spacing-sm);
  color: var(--color-danger);
}

.error-boundary__message {
  color: var(--color-text-muted);
  margin-bottom: var(--spacing-lg);
  font-size: var(--font-size-sm);
}

.error-boundary__btn {
  padding: var(--spacing-sm) var(--spacing-xl);
  background: var(--color-primary);
  color: var(--color-text-inverse);
  border: none;
  border-radius: var(--radius);
  font-weight: 600;
  transition: background var(--transition);
}

.error-boundary__btn:hover {
  background: var(--color-primary-hover);
}
</style>
