import { reactive, computed } from 'vue'

/**
 * Composable: useFormValidation
 *
 * Vue.js Concepts Demonstrated:
 * - reactive() for mutable state objects
 * - computed() for derived state (validity checks)
 * - Composable returning reactive state + methods
 * - Generic validation rule system
 *
 * Usage:
 *   const { errors, validate, isValid, clearErrors } = useFormValidation()
 *   validate('email', value, [required, emailFormat])
 */

export type ValidationRule = (value: string) => string | true

/** Built-in validation rules */
export const required: ValidationRule = (v) => (v.trim() ? true : 'This field is required')

export const minLength =
  (min: number): ValidationRule =>
  (v) =>
    v.length >= min ? true : `Minimum ${min} characters`

export const maxLength =
  (max: number): ValidationRule =>
  (v) =>
    v.length <= max ? true : `Maximum ${max} characters`

export const postalCode: ValidationRule = (v) =>
  /^\d{4,5}$/.test(v) ? true : 'Invalid postal code'

export function useFormValidation() {
  // reactive() is used here instead of ref() because we need
  // a mutable object where keys are added/removed dynamically
  const errors = reactive<Record<string, string>>({})

  /**
   * Validates a single field against one or more rules.
   * Returns true if all rules pass, false otherwise.
   */
  function validate(field: string, value: string, rules: ValidationRule[]): boolean {
    for (const rule of rules) {
      const result = rule(value)
      if (result !== true) {
        errors[field] = result
        return false
      }
    }
    delete errors[field]
    return true
  }

  function clearField(field: string) {
    delete errors[field]
  }

  function clearErrors() {
    Object.keys(errors).forEach((key) => delete errors[key])
  }

  // computed() creates a cached, reactive derived value
  const isValid = computed(() => Object.keys(errors).length === 0)
  const errorCount = computed(() => Object.keys(errors).length)

  return { errors, validate, clearField, clearErrors, isValid, errorCount }
}
