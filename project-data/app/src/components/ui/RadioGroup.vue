<script setup lang="ts">
/**
 * Component: RadioGroup
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineModel() for single-value radio v-model binding.
 * - withDefaults() for all optional props.
 */

const model = defineModel<string>({ default: '' })

const props = withDefaults(
  defineProps<{
    header?: string
    labels: string[]
    name?: string
    note?: string
    bold?: boolean
  }>(),
  {
    header: undefined,
    name: 'radio-group',
    note: undefined,
    bold: false,
  },
)
</script>

<template>
  <div class="radio-group">
    <label v-if="props.header" class="radio-group__header">{{ props.header }}</label>
    <div v-for="label in props.labels" :key="label" class="radio-group__item">
      <input :id="label" v-model="model" type="radio" :name="props.name" :value="label" />
      <div>
        <label :class="{ 'radio-group__label--bold': props.bold }" :for="label">
          {{ label }}
        </label>
        <div v-if="props.note" class="radio-group__note">{{ props.note }}</div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.radio-group {
  margin-bottom: var(--spacing-md);
}

.radio-group__header {
  display: block;
  font-weight: 600;
  margin-bottom: var(--spacing-sm);
}

.radio-group__item {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  padding: var(--spacing-xs) 0;
}

.radio-group__item label {
  cursor: pointer;
  margin: 0;
}

.radio-group__label--bold {
  font-weight: 600;
}

.radio-group__note {
  font-size: var(--font-size-sm);
  color: var(--color-text-muted);
}
</style>
