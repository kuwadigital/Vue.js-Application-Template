<template>
  <div>

    <radio-bar :data="schema.radioBar"/>
    
    <form-header :data="schema.formHeader"/>

    <div class="form__container">
      <check-box-toggle :data="checkboxToggle"/>
      
      <check-box :data="checkbox1"/>

      <radio-button :data="radioButton"/>

      <toggle :data="{...toggle, tooltipAlignment: 'mid'}"/>

      <check-box :data="checkbox2"/>

      <input-box :data="inputBox"/>
    </div>

  </div>
</template>

<script>
import CheckBox from '../FormComponents/CheckBox.vue'
import CheckBoxToggle from '../FormComponents/CheckBoxToggle.vue'
import FormHeader from '../FormComponents/FormHeader.vue'
import InputBox from '../FormComponents/InputBox.vue'
import RadioBar from '../FormComponents/RadioBar.vue'
import RadioButton from '../FormComponents/RadioButton.vue'
import Toggle from '../FormComponents/Toggle.vue'


export default {
    name: "FormStep1",
    props : ['schema'],
    components : {
        RadioBar,
        FormHeader,
        CheckBox,
        RadioButton,
        Toggle,
        InputBox,
        CheckBoxToggle

    },
    data(){
      return {
        radioBar : this.schema.radioBar,
        formHeader: this.schema.formHeader,
        checkboxToggle: {label : this.schema.checkbox1.label1}, 
        checkbox1 : {header: this.schema.checkbox1?.header, labels : [this.schema.checkbox1?.label2,this.schema.checkbox1?.label3]},
        radioButton : this.schema.radioButton,    
        toggle : this.schema.toggle,
        checkbox2 : {header: this.schema.checkbox2?.header, labels : [this.schema.checkbox2?.label1,this.schema.checkbox2?.label2]},
        inputBox: {label: this.schema.inputBox?.label, placeholder: this.schema.inputBox?.label }
      }
    }
}
</script>

<style>

</style>