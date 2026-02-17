import { ref, onMounted, onUnmounted } from 'vue'

export function useDevice() {
  const isMobile = ref(false)
  const isTablet = ref(false)
  const isDesktop = ref(true)

  function updateDevice() {
    const width = window.innerWidth
    isMobile.value = width < 768
    isTablet.value = width >= 768 && width < 1024
    isDesktop.value = width >= 1024
  }

  let resizeObserver: (() => void) | null = null

  onMounted(() => {
    updateDevice()
    window.addEventListener('resize', updateDevice, { passive: true })
    resizeObserver = () => window.removeEventListener('resize', updateDevice)
  })

  onUnmounted(() => {
    resizeObserver?.()
  })

  return { isMobile, isTablet, isDesktop }
}
