import { defineStore } from 'pinia'
import { ref, watch } from 'vue'

/**
 * Pinia Store: useThemeStore
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - watch() with immediate: true for initialization
 * - DOM manipulation via watchers (applying data-theme attribute)
 * - localStorage for preference persistence
 * - Respecting OS prefers-color-scheme via matchMedia
 */
export const useThemeStore = defineStore('theme', () => {
  type Theme = 'light' | 'dark'

  /** Detect OS preference as the default */
  function getSystemTheme(): Theme {
    return window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light'
  }

  const saved = localStorage.getItem('theme') as Theme | null
  const theme = ref<Theme>(saved ?? getSystemTheme())

  /** Toggle between light and dark */
  function toggle() {
    theme.value = theme.value === 'light' ? 'dark' : 'light'
  }

  function setTheme(value: Theme) {
    theme.value = value
  }

  const isDark = ref(theme.value === 'dark')

  /**
   * watch() with { immediate: true } runs the callback right away,
   * ensuring the DOM is updated on initial load (not just on change).
   * This is critical for SSR hydration and page-load theming.
   */
  watch(
    theme,
    (newTheme) => {
      document.documentElement.setAttribute('data-theme', newTheme)
      localStorage.setItem('theme', newTheme)
      isDark.value = newTheme === 'dark'
    },
    { immediate: true },
  )

  return { theme, isDark, toggle, setTheme }
})
