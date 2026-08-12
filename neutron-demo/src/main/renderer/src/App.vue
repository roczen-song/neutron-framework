<script setup lang="ts">
import HelloWorld from './components/HelloWorld.vue'
import {neutron, type Point} from "./neutron/neutron.ts";
import iconClose from './assets/icon/close.svg'
import iconMinimize from './assets/icon/minimize.svg'
import iconMaximizeTrue from './assets/icon/maximize-true.svg'
import iconMaximizeFalse from './assets/icon/maximize-false.svg'
import {computed, ref} from "vue";

const isMaximize = ref(false)
const iconMaximize = computed(() => {
  return isMaximize.value ? iconMaximizeTrue : iconMaximizeFalse
})

async function test() {
  const map = new Map<string, Point>()
  map.set("test", {x: 1, y: 2})
  console.log(map)
  const {payload} = await neutron.demo.testComplex({x: 1, y: 2}, [{x: 1, y: 2}], [{x: 1, y: 2}], map)
  console.log(payload)
}

function handleMoveStart(e: MouseEvent) {
  neutron.window.moveStart({x: e.clientX, y: e.clientY})
}

test()
</script>

<template>
  <div class="neutron-window-dragable title-bar" @mousedown="handleMoveStart">
    <div class="window-control-group neutron-window-nodrag">
      <button @click="() => neutron.window.minimize()">
        <img :src="iconMinimize" alt="">
      </button>
      <button @click="() => { neutron.window.maximize(!isMaximize);isMaximize = !isMaximize }">
        <img :src="iconMaximize" alt="">
      </button>
      <button @click="() => neutron.window.close()">
        <img :src="iconClose" alt="">
      </button>
    </div>
  </div>
  <div style="width: 100%; height: 100%;overflow-x: auto;overflow-y: auto">
    <HelloWorld/>
  </div>
</template>
<style scoped>
.title-bar {
  width: 100%;
  height: 30px;
  background-color: #444444;
  display: flex;
  align-items: center;
  justify-content: end;

}

.window-control-group {
  display: flex;
  height: 100%;
}

.window-control-group button {
  width: 48px;
  border: none;
  background-color: #444444;
}

.window-control-group button:hover {
  background-color: #313131;
}

.window-control-group button:nth-child(3):hover {
  background-color: #9a4848;
}

.window-control-group button img {
  width: 20px;
  height: 100%;
}
</style>
