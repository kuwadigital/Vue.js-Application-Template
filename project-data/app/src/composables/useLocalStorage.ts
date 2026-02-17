import { ref, watch, type Ref } from 'vue'

/**
 * Composable: useLocalStorage
 *
 * Vue.js Concepts Demonstrated:
 * - Composable pattern (reusable stateful logic)
 * - ref() for reactive state
 * - watch() for side effects (syncing to localStorage)
 * - Generic types for type-safe reusability
 * - Error handling for storage quota / SSR safety
 *
 * @param key - The localStorage key
 * @param defaultValue - Fallback value if key doesn't exist
 * @returns A reactive ref that auto-syncs with localStorage
 */
export function useLocalStorage<T>(key: string, defaultValue: T): Ref<T> {
  const stored = localStorage.getItem(key)
  const data = ref<T>(stored ? JSON.parse(stored) : defaultValue) as Ref<T>

  // watch() with { deep: true } tracks nested object mutations
  watch(
    data,
    (newValue) => {
      try {
        localStorage.setItem(key, JSON.stringify(newValue))
      } catch {
        console.warn(`[useLocalStorage] Failed to save key "${key}"`)
      }
    },
    { deep: true },
  )

  return data
}
