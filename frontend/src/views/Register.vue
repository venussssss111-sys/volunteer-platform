<template>
  <div class="wrap">
    <el-card class="box">
      <h2 style="text-align:center">注册</h2>
      <el-form :model="form" label-width="70px">
        <el-form-item label="用户名"><el-input v-model="form.username" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" type="password" show-password /></el-form-item>
        <el-form-item label="角色">
          <el-radio-group v-model="form.role">
            <el-radio label="VOLUNTEER">学生志愿者</el-radio>
            <el-radio label="ORGANIZER">志愿组织方</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="昵称"><el-input v-model="form.nickname" /></el-form-item>
        <el-button type="primary" style="width:100%" @click="submit">注册</el-button>
        <div style="text-align:right;margin-top:8px"><router-link to="/login">已有账号？去登录</router-link></div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { register } from '../api/auth'
const router = useRouter()
const form = reactive({ username: '', password: '', role: 'VOLUNTEER', nickname: '' })
const submit = async () => { await register(form); ElMessage.success('注册成功'); router.push('/login') }
</script>

<style scoped>
.wrap { display:flex; justify-content:center; align-items:center; min-height:100vh; background:#f5f7fa }
.box { width: 420px }
</style>
