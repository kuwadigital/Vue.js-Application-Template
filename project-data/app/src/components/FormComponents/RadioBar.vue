<template>
    <div class="rounded py-3 px-5 grey lighten-2 d-flex flex-row justify-content-around flex-wrap">
        
        <div class="d-flex align-items-center">
            <input type="radio" name="radio1" :id="label1">
            <label class="ml-1 mb-0" :for="label1">{{label1}}</label>
        </div>

        <div class="d-flex align-items-center">
            <input type="radio" name="radio1" :id="label2">
            <label class="ml-1 mb-0" :for="label2">{{label2}}</label>
        </div>

        <div class="underline">{{text1}}</div>
        <div class="underline">{{text2}}</div>
  </div>
</template>

<script>


export default {
    name: "RadioBar",
    props : ['data'],
    data() {
        return {
            label1 : this.data.label1,
            label2 : this.data.label2,
            text1 : this.data.text1,
            text2 : this.data.text2,
        }
    }

}

</script>

<style>


</style>