<template>
  <div class="no-border rounded grey lighten-3 p-4">
      <h4 class="font-weight-bold">{{label}}</h4>
      <div class="d-flex flex-wrap justify-content-center">
          <div class="rounded-pill border border-light white m-1 px-2 py-1" v-for="(item,index) in items" :key="index">
              {{item}}
          </div>
      </div>
  </div>
</template>

<script>

export default {
    name: "RadioOptionsBar",
    props : ['data'],
    data(){
        return {
            label : this.data.label,
            items : this.data.items
        }
    }

}
</script>

<style>

</style>