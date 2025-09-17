<template>
    <div class="stepper">
        <!-- stepper-start -->
        <div class="main__container" :class="!isDesktop ? 'd-flex justify-content-evenly' : ''">
            <h5>{{header}}</h5>
            <div v-if="isDesktop" class="top m-3">
                <div v-for="(item, index) in options.headers" :class="{'step-header': true, 'active': index <= currentPosition,
                'start': index === 0, 'end': index === options.headers.length}" :key="index">
                    <div class="header-indicator" v-if="index != 2">
                        <div class="step-header-line" v-if="index > 0">

                        </div>
                        <div class="step-header-content" @click="slideTo(index)">
                            {{index == 3 ? index : index+1}}
                        </div>
                    </div>
                    <div class="title" :class="{'title': true, }" v-if="index != 2">
                        {{item.title}}
                    </div>
                </div>
            </div>
            <h5 class="font-weight-bold">{{money}}</h5>
        </div>
        <!-- stepper-end -->

        <div v-if="!isDesktop" class="top m-3">
            <div v-for="(item, index) in options.headers" :class="{'step-header': true, 'active': index <= currentPosition,
                'start': index === 0, 'end': index === options.headers.length}" :key="index">
                <div class="header-indicator" v-if="index != 2">
                    <div class="step-header-line" v-if="index > 0">

                    </div>
                    <div class="step-header-content" @click="slideTo(index)">
                        {{index == 3 ? index : index+1}}
                    </div>
                </div>
                <div class="title" :class="{'title': true, }" v-if="index != 2">
                    {{item.title}}
                </div>
            </div>
        </div>

        <div style="width:100%">
            <transition-group :name="transitionType" class="body" mode="out-in" >
                <div v-for="(item, index) in options.headers" :key="'step' + index" v-show="currentPosition === index"
                     :class="{'steps-item':true}">
                    <slot :name="'step-' + (index+1)"></slot>
                </div>
            </transition-group>
        </div>
        <div class="foot">
            <mdb-btn color="grey" v-if="currentPosition > 0" class="prev-button" type="button" @click="prev()">{{options.prevText ? options.prevText : 'Prev' }}</mdb-btn>
            <mdb-btn color="orange" v-if="currentPosition < options.headers.length - 1"  type="button" @click="next()">{{options.nextText ? options.nextText : 'Next' }}</mdb-btn>
        </div>
    </div>
</template>

<script>
import {mdbBtn} from 'mdbvue';
import {deviceInfo} from '../device';

  export default {
    name: 'Stepper',
    props: ['options', 'header', 'money'],
    components:{
        mdbBtn
    },
    data () {
      return {
        currentPosition: 0,
        transitionType: 'slide',
        isDesktop: deviceInfo.isDesktop
      }
    },
    methods: {
      next () {
        if (this.currentPosition < this.options.headers.length - 1) {
          this.transitionType = 'stepper-slide-1'
          this.currentPosition++
        }
      },
      prev () {
        if (this.currentPosition > 0) {
          this.transitionType = 'stepper-slide-2'
          this.currentPosition--
        }
      },
      slideTo (index) {
        if(this.currentPosition === index) return
        if(this.currentPosition > index){
          this.transitionType = 'stepper-slide-2'
        } else {
          this.transitionType = 'stepper-slide-1'
        }
        this.currentPosition = index;
      }
    }
  }
</script>
<style scoped>
.main__container {
    display: grid;
    width: 100%;
    grid-template-columns: repeat(3, 1fr);
    align-items: center;
    justify-content: space-evenly;
    text-align: center;
}

.top{
    display: flex;
    flex-direction: row;
    overflow-x: auto;
    padding: 10px;
    width: 100%;
    justify-content: center;
    padding-right: 6rem;
}
.step-header{
    display: flex;
    flex-direction: column;
}
.header-indicator{
    display: flex;
    flex-direction: row;
    align-items: center;
    justify-content: center;
}
.step-header.start > .header-indicator{
    align-self: flex-end;
}
.step-header-line{
    display: inline-flex;
    width: 100px;
    height: 3px;
    background-color: #ddd;
}
@media screen and (max-width: 768px){
    .stepper {
        padding: 0 !important;
    }
    .step-header-line {
        width: 70px;
    }
}
.step-header-content{
    display: inline-flex;
    width: 40px;
    height: 40px;
    border-radius: 50%;
    background-color: #ddd;
    color: white;
    align-items: center;
    justify-content: center;
    cursor: pointer;
}
.step-header.active .step-header-content,
.step-header.active .step-header-line {
    background-color: black;
}
.title{
    display: inline-flex;
    align-self: flex-end;
    text-transform: capitalize;
    width: 100px;
    position: relative;
    right: -10%;
    justify-content: center;
}
.step-header.start > .title{
    right: -35%;
}

.steps-item{
    min-width: 100%;
}
.body{
    display: flex;
    flex-direction: row;
    flex-wrap: nowrap;
    min-width:100%;
    flex-shrink: 0;
}
.foot{
    display: flex;
    width: 100%;
    flex-direction: row;
    justify-content: flex-end;
}

button{
    color: white;
    background-color: green;
    border: 0;
    outline: 0;
    border-radius: 2px;
}
.stepper{
    padding: 20px;
    display: flex;
    flex-direction: column;
    align-items: center;
}



.stepper-slide-1-enter-active {
    animation: slide-in .3s;
}
.stepper-slide-1-leave-active {
     animation: slide-out .3s;
}
@keyframes slide-in {
    0% {
        transform: translateX(100%);
    }
    100% {
        transform: translateX(0);
    }
}
@keyframes slide-out {
    0% {
        transform: translateX(0);
    }
    100% {
        transform: translateX(-100%);
    }
}

.stepper-slide-2-enter-active {
    animation: slide2-in .3s;
}
.stepper-slide-2-leave-active {
    animation: slide2-out .3s;
}
@keyframes slide2-in {
    0% {
        transform: translateX(-100%);
    }
    100% {
        transform: translateX(0);
    }
}
@keyframes slide2-out {
    0% {
        transform: translateX(0);
    }
    100% {
        transform: translateX(100%);
    }
}
</style>
