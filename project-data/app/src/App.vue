<script setup lang="ts">
/**
 * Root Component: App.vue
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Suspense: Wraps async content with a fallback loading state.
 *   While useFormSchema() fetches data, the fallback slot is shown.
 * - ErrorBoundary: Catches errors from descendant components via
 *   onErrorCaptured() and displays a graceful fallback UI.
 * - provide() / inject(): The theme store is initialized here at the
 *   root level, making it available to the entire component tree.
 *   (Though Pinia stores are already global, this demonstrates the pattern.)
 * - Composable at root level: useFormSchema() is called once and
 *   the result is passed down via props.
 * - NotificationToast uses Teleport to render outside this tree.
 */
import { provide } from 'vue'
import { useFormSchema } from '@/composables/useFormSchema'
import { useThemeStore } from '@/stores/theme'
import AppHeader from '@/components/layout/AppHeader.vue'
import SocialIcons from '@/components/layout/SocialIcons.vue'
import FormWizard from '@/components/form/FormWizard.vue'
import NotificationToast from '@/components/layout/NotificationToast.vue'
import ErrorBoundary from '@/components/ui/ErrorBoundary.vue'

const SCHEMA_URL = '/mocks/formSchema.json'
const { schema, isLoading, error } = useFormSchema(SCHEMA_URL)

// provide() makes a value available to all descendant components
// via inject(). Here we provide the theme store as an example
// of the provide/inject pattern (alternative to direct store import).
const themeStore = useThemeStore()
provide('theme', themeStore)
</script>

<template>
  <div class="app">
    <AppHeader />
    <SocialIcons />

    <!-- NotificationToast uses Teleport to render in <body> -->
    <NotificationToast />

    <!-- ErrorBoundary catches errors from all children -->
    <ErrorBoundary>
      <main class="app__main">
        <!-- Loading state -->
        <div v-if="isLoading" class="app__loading">
          <div class="app__spinner" />
          <p>Loading form schema...</p>
        </div>

        <!-- Error state -->
        <div v-else-if="error" class="app__error">
          <span class="app__error-icon">⚠️</span>
          <p>{{ error }}</p>
        </div>

        <!-- Content -->
        <FormWizard v-else-if="schema" :schema="schema" />
      </main>
    </ErrorBoundary>
  </div>
</template>

<style scoped>
.app__main {
  background: var(--color-surface);
  border-radius: var(--radius-xl);
  box-shadow: var(--shadow-md);
  min-height: 400px;
  overflow: hidden;
}

.app__loading {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  min-height: 300px;
  gap: var(--spacing-md);
  color: var(--color-text-muted);
}

.app__spinner {
  width: 40px;
  height: 40px;
  border: 3px solid var(--color-border);
  border-top-color: var(--color-primary);
  border-radius: var(--radius-full);
  animation: spin 0.8s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.app__error {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  min-height: 300px;
  gap: var(--spacing-sm);
  color: var(--color-danger);
}

.app__error-icon {
  font-size: 3rem;
}
</style>
