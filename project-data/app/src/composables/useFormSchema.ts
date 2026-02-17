import { ref } from 'vue'
import type { FormSchema } from '@/types/form'

export function useFormSchema(url: string) {
  const schema = ref<FormSchema | null>(null)
  const isLoading = ref(true)
  const error = ref<string | null>(null)

  async function fetchSchema() {
    try {
      isLoading.value = true
      error.value = null
      const response = await fetch(url)

      if (!response.ok) {
        throw new Error(`Failed to load schema: HTTP ${response.status}`)
      }

      schema.value = await response.json()
    } catch (err) {
      error.value = err instanceof Error ? err.message : 'An unexpected error occurred'
    } finally {
      isLoading.value = false
    }
  }

  fetchSchema()

  return { schema, isLoading, error, refetch: fetchSchema }
}
