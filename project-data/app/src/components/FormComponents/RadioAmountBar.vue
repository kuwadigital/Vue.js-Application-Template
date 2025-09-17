<template>
    <div>
        <div class="mt-3 mb-2" v-for="(item,index) in options" :key="index">
            <div class="d-flex justify-content-between">
                <radio-button :data="{labels: [item.label], note: item.leftNote, bold: true}"/>
                <div class="right__side">
                    <div class="tipp" v-if="item.tipp">tipp</div>
                    <div v-else></div>
                    
                    <div>
                        <h4 class="m-0">{{item.amount}}</h4>
                        <span>{{item.rightNote}}</span>
                    </div>
                    
                    <mdb-tooltip v-if="item.tooltip" trigger="hover" :options="{placement: 'right'}">
                        <span slot="tip">{{item.tooltip}}</span>
                        <font-awesome-icon slot="reference" :icon="icon" />
                    </mdb-tooltip>
                </div>
            </div>
            <horizontal-seperator :data="{}" v-if="index !== options.length - 1"/>    
        </div>
    </div>
</template>

<script>

import {  mdbTooltip } from 'mdbvue';
import RadioButton from './RadioButton.vue'
import HorizontalSeperator from '../HorizontalSeperator';
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'
import { faInfoCircle } from '@fortawesome/free-solid-svg-icons' 

export default {
    name : "RadioAmountBar",
    components:{
        RadioButton,
        mdbTooltip,
        FontAwesomeIcon,
        HorizontalSeperator,
    },
    props : ['data'],
    data() {
        return {
            options: this.data,
            icon : faInfoCircle
        }
    }
}
</script>

<style>
    .right__side {
        display: grid;
        width: 200px; 
        grid-template-columns: 1fr 2fr 1fr;
        text-align: center;
        align-items: center;
    }

    .tipp {
        height: 4rem;
        width: 4rem;
        background: #3f9a7a;
        border-radius: 50%;
        display: flex;
        justify-content: center;
        align-items: center;
        font-weight: 700;
        font-size: 1.2rem;
        padding: 5px;
        color: white;
        transform: rotate(25deg);
        text-transform: uppercase;
    }

    @media screen and (max-width: 600px){
        .right__side {
            width: 150px;
        }
    }
</style>