<template>
  <el-container style="min-height: 100vh">
    <el-header style="display:flex;align-items:center;justify-content:space-between;border-bottom:1px solid #eee">
      <div style="font-weight:600;font-size:16px">校园志愿者服务平台</div>
      <div>
        <span style="margin-right:12px">{{ user?.nickname || user?.username }}</span>
        <el-button size="small" @click="onLogout">退出</el-button>
      </div>
    </el-header>
    <el-container>
      <el-aside width="200px" style="border-right:1px solid #eee">
        <el-menu router :default-active="$route.path">
          <el-menu-item index="/home">首页</el-menu-item>
        </el-menu>
      </el-aside>
      <el-main><router-view /></el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
const router = useRouter()
const store = useUserStore()
const user = store.user
onMounted(() => { if (!store.user) store.fetchMe().catch(() => {}) })
const onLogout = async () => { await store.logout(); router.push('/login') }
</script>
