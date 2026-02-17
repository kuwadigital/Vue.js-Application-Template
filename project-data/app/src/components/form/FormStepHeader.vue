<script setup lang="ts">
defineProps<{
  count: string
  label: string
}>()
</script>

<template>
  <div class="form-step-header">
    <span class="form-step-header__counter">{{ count }}</span>
    <h3 class="form-step-header__label">{{ label }}</h3>
  </div>
</template>

<style scoped>
.form-step-header {
  display: flex;
  align-items: center;
  padding: var(--spacing-sm) var(--spacing-2xl);
  margin: var(--spacing-sm) 0;
  background: var(--color-warning);
  border-radius: var(--radius);
}

.form-step-header__counter {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  margin-right: var(--spacing-md);
  font-weight: 700;
  color: var(--color-warning);
  background: #fff;
  border-radius: var(--radius-full);
  flex-shrink: 0;
}

.form-step-header__label {
  font-weight: 700;
  color: #fff;
  margin: 0;
}

@media screen and (max-width: 768px) {
  .form-step-header {
    padding: var(--spacing-sm);
  }
}
</style>
