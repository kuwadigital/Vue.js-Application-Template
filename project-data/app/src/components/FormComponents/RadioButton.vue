<template>
   <div class="form-group">
       <label class="font-weight-bold" v-if="header">{{header}}</label>
        <div class="d-flex align-items-center" v-for="label in labels" :key="label">
            <input class="mr-2" type="radio" name="radio1" :id="label">
            <div>
                <label :class="bold ? 'font-weight-bold' : ''" class="m-0" :for="label">{{label}}</label>
                <div v-if="note">{{note}}</div>
            </div>
        </div>
  </div>
</template>

<script>


export default {
    name: "RadioButton",
    props : ['data'],
    data() {
        return {
            header : this.data.header,
            labels : this.data.labels,
            note: this.data.note,
            bold: this.data.bold || false
        }
    }

}

</script>

<style>

</style>