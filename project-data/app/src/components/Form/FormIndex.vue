<template>
  
    <div>

    <stepper :options="stepperOptions" :header="header" :money="money">
        <div slot="step-1" >
        <form-step-1 :schema="formData.step1"/>
        </div>
        
        <div slot="step-2">
        <form-step-2 :schema="formData.step2" :formButtons="formButtons" :first="true"/>
        </div>
        
        
        <div slot="step-3">
        <form-step-2 :schema="formData.step2" :formButtons="formButtons" :second="true"/>
        </div>

        <div slot="step-4" >
        <form-step-3 :schema="formData.step3"/>
        </div>
    </stepper>
        


    </div>

</template>

<script>

import Stepper from '../../lib/Stepper'
import FormStep1 from './FormStep1'
import FormStep2 from './FormStep2/FormStep2'
import FormStep3 from './FormStep3'

export default {
    name : "FormIndex",
    props: {
        schema : {
            type : Object
        }
    },
    components : {
      FormStep1,
      FormStep2,
      FormStep3,
      Stepper
    },
    data(){
        return {
              formData : this.schema,
              formButtons : this.schema.formButtons,
              header: this.schema.header,
              money: this.schema.money,
              stepperOptions: {
                headers: [
                {title: this.schema.stepper.steps[0].title},
                {title: this.schema.stepper.steps[1].title},
                {title: 'hidden'},
                {title: this.schema.stepper.steps[2].title},
                ],
                prevText: this.schema.formButtons?.back || 'back',
                nextText: this.schema.formButtons?.next || 'next'
              }
        }
    }

}
</script>

<style>

</style>