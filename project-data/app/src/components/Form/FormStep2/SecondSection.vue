<template>

    <div>

        <div class="d-flex justify-content-between align-item-center">
            <h5 class="m-0 font-weight-bold">{{title}}</h5>
            <p class="underline m-0">{{text}}</p>
        </div>

        <!-- Box1 -->
         <div class="box rounded my-2 p-3">
            <div class="d-flex" v-for="(item,index) in box1.left" :key="index">
                <span class="side__left--box1">{{box1.left[index]}}</span>
                <span class="side__right">{{box1.right[index]}}</span>
            </div>
             
         </div>   



        <!-- Box2 -->

        <div class="box rounded my-2 p-3">
            <div class="d-flex " v-for="(item,index) in box2.left" :key="index">
                <span class="side__left--box2">{{box2.left[index]}}</span>
                <span class="side__right">{{box2.right[index]}}</span>
            </div>
            <toggle :data="{...box2.toggle, simple: true}"/>
        </div>

        <input-box :data="input1"/>
        <input-box :data="input2"/>

        <slider :data="slider"/>

    </div>
  
</template>

<script>
import InputBox from '../../FormComponents/InputBox.vue'
import Slider from '../../FormComponents/Slider.vue'
import Toggle from '../../FormComponents/Toggle.vue'
export default {
  components: { Toggle, InputBox, Slider },
    name: "SecondSection",
    props : ['data'],
    data() {
        return {
            title : this.data.title,
            text : this.data.text,
            box1 : this.data.box1,    
            box2 : this.data.box2,   
            input1 : {label: this.data.input1,placeholder: this.data.input1},
            input2: {label: this.data.input2,placeholder: this.data.input2},
            slider: this.data.slider    
        }
    }
}
</script>

<style>

.box {
    border: 1px solid #dee2e6;
}

.side__left--box1 {
    width: 100px;
}
.side__left--box2 {
    width: 200px;
}

.side__right {
    font-weight: 400;
}

</style>