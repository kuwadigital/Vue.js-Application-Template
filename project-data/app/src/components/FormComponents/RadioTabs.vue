<template>

<div class="py-2 text-center d-flex justify-content-around align-items-center">

 <mdb-btn-group class="d-flex justify-content-center align-items-center flex-wrap">
    <mdb-btn :color="activeColor ? 'orange' : 'grey'" @click="activeColor = !activeColor" class="rounded m-2 font-weight-bold">{{left}}</mdb-btn>
    <mdb-btn :color="activeColor ? 'grey' : 'orange'" @click="activeColor = !activeColor" class="rounded m-2 font-weight-bold">{{right}}</mdb-btn>
  </mdb-btn-group>

   <mdb-tooltip trigger="hover" :options="{placement: 'right'}">
    <span slot="tip">{{tooltip}}</span>
    <font-awesome-icon slot="reference" :icon="icon" />
  </mdb-tooltip>
</div>
  
</template>

<script>
  import { mdbBtn, mdbTooltip,mdbBtnGroup } from 'mdbvue';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons'
 


export default {
    name: "RadioTabs",
    components: {
      mdbBtn,
      mdbBtnGroup,
      mdbTooltip,
      FontAwesomeIcon
    },
    props : ['data'],
    data() {
        return {
            left : this.data.label1,
            right: this.data.label2,
            activeColor: false,
            tooltip: this.data.tooltip,
            icon : faInfoCircle
        }
    }

}
</script>

<style>

</style>