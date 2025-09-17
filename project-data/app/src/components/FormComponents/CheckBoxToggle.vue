<template>
  
    <div class="custom-control custom-checkbox">
            <input type="checkbox" class="custom-control-input" @click="onCheck = !onCheck" :id="label">
            <label class="custom-control-label" :for="label">{{label}}</label>
        <div v-show="onCheck">
         <input-box :data="input1" />
         <input-box :data="input2" />
        </div>
    </div>

</template>

<script>
import InputBox from './InputBox.vue'
export default {
  components: { InputBox },
    name: "CheckBox",
    props : ['data'],
    data() {
        return {
            label: this.data.label,
            input1 : {placeholder : "sample name"},
            input2 : {type: "date"},
            onCheck: false
        }
    }
}
</script>

<style>

</style>