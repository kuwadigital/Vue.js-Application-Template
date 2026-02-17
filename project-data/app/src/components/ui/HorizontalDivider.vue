<script setup lang="ts">
const props = withDefaults(
  defineProps<{
    margin?: number
    width?: number
    color?: string
  }>(),
  {
    margin: 10,
    width: 100,
    color: '#ddd',
  },
)
</script>

<template>
  <div
    class="divider"
    :style="{
      width: `${props.width}%`,
      margin: `${props.margin}px 0`,
      borderBottomColor: props.color,
    }"
  />
</template>

<style scoped>
.divider {
  border-bottom: 2px solid;
}
</style>
