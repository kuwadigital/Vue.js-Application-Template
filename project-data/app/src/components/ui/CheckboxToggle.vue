<script setup lang="ts">
const model = defineModel<boolean>({ default: false })

defineProps<{
  label: string
}>()
</script>

<template>
  <div class="checkbox-toggle">
    <div class="checkbox-toggle__control">
      <input :id="label" v-model="model" type="checkbox" />
      <label :for="label">{{ label }}</label>
    </div>
    <div v-show="model" class="checkbox-toggle__fields">
      <slot />
    </div>
  </div>
</template>

<style scoped>
.checkbox-toggle {
  margin-bottom: var(--spacing-md);
}

.checkbox-toggle__control {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.checkbox-toggle__control label {
  cursor: pointer;
}

.checkbox-toggle__fields {
  margin-top: var(--spacing-md);
  padding-left: var(--spacing-lg);
}
</style>
