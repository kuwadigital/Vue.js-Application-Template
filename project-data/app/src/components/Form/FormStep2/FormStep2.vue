<template>
  <div>

    <radio-bar :data="radioBar"/>

    <form-header :data="formHeader"/>

    <div class="form__container">
      <radio-tabs :data="radioTabs"/>


      <!-- First Section -->

      <first-section v-if="first" :data="firstSection"/>  

      <!-- Second Section -->

      <second-section v-if="second" :data="secondSection"/>


    </div>
     

  </div>
  
</template>

<script>
import FormHeader from '../../FormComponents/FormHeader'
import RadioBar from '../../FormComponents/RadioBar.vue'
import RadioTabs from '../../FormComponents/RadioTabs.vue'
import FirstSection from './FirstSection.vue'
import SecondSection from './SecondSection.vue'
export default {
    name: "FormStep2",
    props : ['schema','first','second','formButtons'],
    components : {
        RadioBar, FormHeader,
        RadioTabs,
        FirstSection,
        SecondSection,
    },
    data()
        {
      return {
        radioBar : this.schema.radioBar,
        formHeader: this.schema.formHeader,
        radioTabs :  this.schema.tabs,
        firstSection: this.schema.firstSection , 
        secondSection: this.schema.secondSection ,
        back: this.formButtons.back, 
        next: this.formButtons.next, 
      }
    }

}
</script>

<style>

</style>