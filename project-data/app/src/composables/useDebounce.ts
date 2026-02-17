import { ref, watch, type Ref } from 'vue'

/**
 * Composable: useDebounce
 *
 * Vue.js Concepts Demonstrated:
 * - watch() with cleanup function (onCleanup pattern)
 * - ref() for reactive delayed values
 * - Generic composable signature
 *
 * Delays updating a value until the source stops changing.
 * Useful for search inputs, auto-save, and API calls.
 *
 * @param source - The reactive value to debounce
 * @param delay - Debounce delay in milliseconds
 * @returns A ref that updates after the delay
 */
export function useDebounce<T>(source: Ref<T>, delay: number = 300): Ref<T> {
  const debounced = ref(source.value) as Ref<T>

  watch(source, (newValue) => {
    // Each watch callback can set a timeout;
    // Vue's watch cleanup runs before the next invocation,
    // automatically canceling the previous timer.
    const timer = setTimeout(() => {
      debounced.value = newValue
    }, delay)

    // onCleanup pattern: returned by the watch effect
    // This is Vue 3.5's recommended cleanup approach
    return () => clearTimeout(timer)
  })

  return debounced
}
