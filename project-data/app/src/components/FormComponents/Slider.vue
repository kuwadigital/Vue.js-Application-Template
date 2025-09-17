<template>
  
 <div>
    <div class="d-flex flex-row justify-content-between">
        <label class="font-weight-bold" :for="label">{{label}}</label>
        <mdb-tooltip v-if="tooltip" trigger="hover" :options="{placement: 'right'}">
            <span slot="tip">{{tooltip}}</span>
            <font-awesome-icon slot="reference" :icon="icon" />
        </mdb-tooltip>
    </div>
    <div class="d-flex flex-row justify-content-between">
        <span v-for="(r,index) in range" :key="index">{{r}}</span>
    </div>
    <input type="range" class="custom-range" :id="label">
  </div>

</template>

<script>
import {  mdbTooltip } from 'mdbvue';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons'


export default {
    name: "Slider",
        components:{
        mdbTooltip,
        FontAwesomeIcon,
    },
    props : ['data'],
    data() {
        return {
            label: this.data.label,
            range: this.data.range,
            tooltip: this.data.tooltip || null,
            icon: faInfoCircle
        }
    }
}
</script>

<style>

</style>