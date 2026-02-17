<script setup lang="ts">
/**
 * Component: InputField
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineModel(): Vue 3.4+ macro that simplifies v-model binding.
 *   Replaces the manual defineProps(['modelValue']) + defineEmits(['update:modelValue']) pattern.
 * - withDefaults() + defineProps(): Type-safe props with default values.
 * - Custom directive usage: v-focus (auto-focuses on mount).
 * - Scoped styles with CSS custom properties for theming.
 */

const model = defineModel<string>({ default: '' })

const props = withDefaults(
  defineProps<{
    label?: string
    placeholder?: string
    type?: string
    error?: string
    autofocus?: boolean
  }>(),
  {
    label: '',
    placeholder: '',
    type: 'text',
    error: '',
    autofocus: false,
  },
)
</script>

<template>
  <div class="input-field">
    <label v-if="props.label" class="input-field__label" :for="props.label">
      {{ props.label }}
    </label>
    <input
      :id="props.label"
      v-model="model"
      v-focus="props.autofocus"
      class="input-field__input"
      :class="{ 'input-field__input--error': props.error }"
      :type="props.type"
      :placeholder="props.placeholder"
    />
    <span v-if="props.error" class="input-field__error">{{ props.error }}</span>
  </div>
</template>

<style scoped>
.input-field {
  margin-bottom: var(--spacing-md);
}

.input-field__label {
  display: block;
  font-weight: 600;
  margin-bottom: var(--spacing-xs);
  font-size: var(--font-size-sm);
}

.input-field__input {
  display: block;
  width: 100%;
  padding: 0.625rem var(--spacing-md);
  font-size: var(--font-size-base);
  font-family: inherit;
  color: var(--color-text);
  background: var(--color-surface);
  border: 1px solid var(--color-border);
  border-radius: var(--radius);
  outline: none;
  transition:
    border-color var(--transition),
    box-shadow var(--transition);
}

.input-field__input::placeholder {
  color: var(--color-text-muted);
}

.input-field__input:focus {
  border-color: var(--color-primary);
  box-shadow: 0 0 0 3px rgba(99, 102, 241, 0.15);
}

.input-field__input--error {
  border-color: var(--color-danger);
}

.input-field__input--error:focus {
  box-shadow: 0 0 0 3px rgba(239, 68, 68, 0.15);
}

.input-field__error {
  display: block;
  margin-top: var(--spacing-xs);
  font-size: var(--font-size-xs);
  color: var(--color-danger);
}
</style>
