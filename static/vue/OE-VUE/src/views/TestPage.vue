<template>
  <div class="fullscreen-container">
    <div class="test-page-content">
      <h1>Test Page</h1>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
const message = ref('Hello Vue 3')
</script>

<style scoped>
.fullscreen-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100vw;
  height: 100vh;
  background-color: #f5f5f5;
  padding: 0;
  margin: 0;
  box-sizing: border-box;
  position: fixed;
  left: 0;
  top: 0;
  right: 0;
  bottom: 0;
  z-index: 1;
  overflow: hidden;
}

.test-page-content {
  width: 100%;
  max-width: 800px;
  padding: 20px;
  text-align: center;
}

.test-page-content h1 {
  font-size: 2.5rem;
  color: #333;
  margin-bottom: 20px;
}
</style>