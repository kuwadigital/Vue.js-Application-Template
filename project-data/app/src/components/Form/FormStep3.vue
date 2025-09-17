<template>
  <div>

    <radio-options-bar :data="radioOptionsBar"/>
    
    <form-header :data="formHeader"/>

    <div class="form__container">
      <radio-amount-bar :data="radioOptions"/>

      <!-- Mobile -->
      <div class="my-2" v-if="isMobile || isTablet">
          <div v-for="(box,index) in mobileBoxes" :key="index">
              <div class="p-2 px-2" :class="index % 2 === 0 ? 'grey' : ''">
                <component :is="componentMap[box.component]" :data="box" />
              </div>
          </div>
      </div>


      <!-- Desktop -->
      <div v-if="!isMobile">
          <div v-for="(box,index) in desktopBoxes" :key="index">
            <div :class="index % 2 === 0 ? 'grey' : ''" class="p-2 px-3 d-flex justify-content-between align-items-center" >
                <div style="width: 48%">
                  <component  :is="componentMap[box.box1.component]" :data="box.box1" />
                </div>
                <div style="width: 48%">
                  <component  :is="componentMap[box.box2.component]" :data="box.box2" />
                </div>
            </div>
          </div>
      </div>

    </div>
  </div>
</template>

<script>
import CheckBox from '../FormComponents/CheckBox.vue'
import FormHeader from '../FormComponents/FormHeader.vue'
import RadioAmountBar from '../FormComponents/RadioAmountBar.vue'
import RadioOptionsBar from '../FormComponents/RadioOptionsBar.vue'
import Slider from '../FormComponents/Slider.vue'
import Toggle from '../FormComponents/Toggle.vue'
import {deviceInfo} from '../../device';



export default {
    name: "FormStep3",
    props : ['schema'],
    components : {
        RadioOptionsBar,
        FormHeader,
        RadioAmountBar,
        Slider,
        Toggle,
        CheckBox
    },
    data(){
      return {
        radioOptionsBar : this.schema.radioOptionsBar,
        formHeader: this.schema.formHeader,  
        radioOptions: this.schema.radioOptions,
        greyWhiteBoxes: this.schema.greyWhiteBoxes,
        componentMap :  {
          checkbox : 'check-box',
          toggle : 'toggle',
          slider :  'slider'
        },
        isMobile : deviceInfo.isMobile,
        isTablet : deviceInfo.isTablet
      }
    },
    computed: {
        mobileBoxes() {
          return this.greyWhiteBoxes;
        } ,
        desktopBoxes() {
          const desktopBox = [];
          for (let index = 0; index < this.greyWhiteBoxes.length; index += 2) {
            const element = this.greyWhiteBoxes[index];
            const element2 = this.greyWhiteBoxes[index+1];
            const obj = {  box1: element, box2: element2 }
            desktopBox.push(obj) 
          }

          return desktopBox;
        }     
    }


}
</script>

<style scoped>
  .grey {
    background: #efefef !important;
  }
</style>