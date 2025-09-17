<template>
    <div>
            <input-box :data="input1"/>
            <input-box :data="input2"/>
            <input-box :data="input3"/>
            <input-box :data="input4"/>
            <input-box :data="input5"/>
    </div>
</template>

<script>
import InputBox from '../../FormComponents/InputBox.vue'
export default {
  components: { InputBox },
    name:"FirstSection",
    props : ['data'],
    data(){
        return {
            input1 : {label: this.data.input1, placeholder: 'Bitte eingeben oder auswahlen'},
            input2 : {label: this.data.input2, placeholder: 'Bitte eingeben oder auswahlen'},
            input3 : {label: this.data.input3, placeholder: 'Bitte eingeben oder auswahlen'},
            input4 : {label: this.data.input4, placeholder: 'Bitte eingeben oder auswahlen', type: 'date'},
            input5 : {label: this.data.input5, placeholder: 'Bitte eingeben oder auswahlen', type: 'date'},
        }
    }
}
</script>

<style>

</style>