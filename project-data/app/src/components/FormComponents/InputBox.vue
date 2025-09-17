<template>
  <div class="form-group">
    <label class="font-weight-bold" :for="label"><span>{{label}}</span></label>
    <input class="form-control" :placeholder="placeholder" :type="type" :id="label">
  </div>
  
</template>

<script>
export default {
    name : "InputBox",
    props : ['data'],
    data() {
        return{
            label : this.data.label || '',
            type : this.data.type || 'text',
            placeholder: this.data.placeholder || ''
        }
    }

}
</script>

<style>

</style>