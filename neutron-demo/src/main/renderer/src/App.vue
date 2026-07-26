<script setup lang="ts">
import HelloWorld from './components/HelloWorld.vue'
import {neutron, type Point} from "./neutron/neutron.ts";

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
    <div class="neutron-window-nodrag" style="float: right">
      <button @click="() => neutron.window.minimize()">-</button>
      <button @click="() => neutron.window.maximize(true)">口</button>
      <button @click="() => neutron.window.close()">x</button>
    </div>
  </div>
  <HelloWorld/>
</template>
<style scoped>
.title-bar {
  width: 100%;
  height: 30px;
  background-color: #333;
  color: white;
  display: flex;
  align-items: center;
  justify-content: end;
}
</style>
