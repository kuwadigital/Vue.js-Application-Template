<template>
  <div :style="style"/>
</template>

<script>
export default {
    name: "HorizontalSeperator",
    props : ['data'],
    data() {
        let margin = this.data?.margin || 10,
          width = this.data?.width || 100,
          color = this.data?.color || "#ddd"
        return {
            style: {
              width: `${width}%`,
              margin: `${margin}px 0`,
              borderBottom: `2px solid ${color}`
            }
        }
    }

}
</script>

<style  scoped>

</style>