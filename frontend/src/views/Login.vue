<template>
  <div class="wrap">
    <el-card class="box">
      <h2 style="text-align:center">登录</h2>
      <el-form :model="form" label-width="70px">
        <el-form-item label="用户名"><el-input v-model="form.username" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" type="password" show-password /></el-form-item>
        <el-button type="primary" style="width:100%" :loading="loading" @click="submit">登录</el-button>
        <div style="text-align:right;margin-top:8px"><router-link to="/register">没有账号？去注册</router-link></div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../stores/user'
const router = useRouter(); const store = useUserStore(); const loading = ref(false)
const form = reactive({ username: '', password: '' })
const submit = async () => {
  loading.value = true
  try { await store.login(form); ElMessage.success('登录成功'); router.push('/home') }
  finally { loading.value = false }
}
</script>

<style scoped>
.wrap { display:flex; justify-content:center; align-items:center; min-height:100vh; background:#f5f7fa }
.box { width: 380px }
</style>
