<script setup lang="ts">
/**
 * Component: CheckboxGroup
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - defineModel() with array type for multi-select v-model.
 *   When using v-model on a checkbox with an array, Vue automatically
 *   pushes/removes the value from the array.
 */
import TooltipIcon from './TooltipIcon.vue'

const model = defineModel<string[]>({ default: () => [] })

defineProps<{
  header?: string
  labels: string[]
  tooltip?: string
}>()
</script>

<template>
  <div class="checkbox-group">
    <div v-if="header || tooltip" class="checkbox-group__header">
      <label v-if="header" class="checkbox-group__title">{{ header }}</label>
      <TooltipIcon v-if="tooltip" :text="tooltip" />
    </div>
    <div v-for="label in labels" :key="label" class="checkbox-group__item">
      <!-- v-model on checkbox with array: Vue auto-manages the array -->
      <input :id="label" v-model="model" type="checkbox" :value="label" />
      <label :for="label">{{ label }}</label>
    </div>
  </div>
</template>

<style scoped>
.checkbox-group {
  margin-bottom: var(--spacing-md);
}

.checkbox-group__header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-sm);
}

.checkbox-group__title {
  font-weight: 600;
}

.checkbox-group__item {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  padding: var(--spacing-xs) 0;
}

.checkbox-group__item label {
  cursor: pointer;
}
</style>
