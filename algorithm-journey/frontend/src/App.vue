<script setup>
import { computed, onMounted, ref } from 'vue'

const packages = ref([])
const items = ref([])
const total = ref(0)
const keyword = ref('')
const activePkg = ref('')
const selected = ref(null)
const stdin = ref('')
const output = ref('')
const running = ref(false)
const meta = ref(null)
const errorMsg = ref('')

const filtered = computed(() => {
  const kw = keyword.value.trim().toLowerCase()
  return items.value.filter((it) => {
    const pkgOk = !activePkg.value || it.pkg === activePkg.value
    const kwOk = !kw || it.id.toLowerCase().includes(kw)
    return pkgOk && kwOk
  })
})

async function loadIndex() {
  const [listRes, pkgRes] = await Promise.all([
    fetch('/api/algorithms'),
    fetch('/api/algorithms/packages')
  ])
  const list = await listRes.json()
  total.value = list.total
  items.value = list.items
  packages.value = await pkgRes.json()
}

async function run() {
  if (!selected.value || running.value) return
  running.value = true
  output.value = ''
  meta.value = null
  errorMsg.value = ''
  try {
    const res = await fetch('/api/algorithms/run', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id: selected.value.id, input: stdin.value })
    })
    const data = await res.json()
    if (!res.ok) {
      errorMsg.value = data.message || data.error || `HTTP ${res.status}`
      return
    }
    output.value = data.output || '(该方法没有打印任何内容)'
    meta.value = { elapsedMs: data.elapsedMs, timedOut: data.timedOut, error: data.error }
  } catch (e) {
    errorMsg.value = String(e)
  } finally {
    running.value = false
  }
}

onMounted(loadIndex)
</script>

<template>
  <div class="page">
    <header class="hero">
      <div>
        <h1>Note</h1>
        <p>{{ total }} 个可执行入口 · 算法模块的 HTTP 边界</p>
      </div>
      <input v-model="keyword" class="search" placeholder="按包名或类名搜索，如 A00tool / class034" />
    </header>

    <main class="layout">
      <aside class="panel packages">
        <div class="panel-title">包（{{ packages.length }}）</div>
        <button class="pkg" :class="{ on: activePkg === '' }" @click="activePkg = ''">全部</button>
        <button
          v-for="p in packages"
          :key="p.pkg"
          class="pkg"
          :class="{ on: activePkg === p.pkg }"
          @click="activePkg = p.pkg"
        >
          <span>{{ p.pkg }}</span><em>{{ p.count }}</em>
        </button>
      </aside>

      <section class="panel list">
        <div class="panel-title">算法（{{ filtered.length }}）</div>
        <button
          v-for="it in filtered"
          :key="it.id"
          class="item"
          :class="{ on: selected && selected.id === it.id }"
          @click="selected = it; output = ''; meta = null; errorMsg = ''"
        >
          <span class="cls">{{ it.name }}</span>
          <span class="pkgname">{{ it.pkg }}</span>
        </button>
      </section>

      <section class="panel run">
        <div class="panel-title">执行</div>
        <div class="selected">{{ selected ? selected.id : '左侧选一个算法' }}</div>
        <label class="field">
          <span>标准输入（喂给 System.in，多数 demo 需要）</span>
          <textarea v-model="stdin" rows="4" placeholder="例如：&#10;5&#10;3 1 4 1 5"></textarea>
        </label>
        <button class="go" :disabled="!selected || running" @click="run">
          {{ running ? '执行中…' : '运行' }}
        </button>
        <div v-if="meta" class="meta">
          耗时 {{ meta.elapsedMs }} ms
          <span v-if="meta.timedOut" class="warn">· 超时已中断</span>
          <span v-if="meta.error" class="warn">· {{ meta.error }}</span>
        </div>
        <div v-if="errorMsg" class="err">{{ errorMsg }}</div>
        <pre class="console">{{ output || '结果会打印在这里' }}</pre>
      </section>
    </main>
  </div>
</template>

<style scoped>
.page {
  min-height: 100%;
  padding: 28px 32px 40px;
  box-sizing: border-box;
}
.hero {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: flex-end;
  justify-content: space-between;
  margin-bottom: 20px;
}
h1 {
  margin: 0 0 6px;
  font-size: 22px;
  color: #0f172a;
}
.hero p {
  margin: 0;
  color: #64748b;
  font-size: 13px;
}
.search {
  flex: 0 1 320px;
  padding: 9px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  font-size: 14px;
  outline: none;
  background: #fff;
}
.search:focus {
  border-color: #0f766e;
}
.layout {
  display: grid;
  grid-template-columns: 200px minmax(220px, 1fr) minmax(280px, 1.2fr);
  gap: 14px;
  align-items: start;
}
@media (max-width: 900px) {
  .layout {
    grid-template-columns: 1fr;
  }
}
.panel {
  background: #fff;
  border: 1px solid #e2e8f0;
  border-radius: 12px;
  padding: 12px;
  max-height: 68vh;
  overflow: auto;
  box-sizing: border-box;
}
.panel-title {
  font-size: 12px;
  font-weight: 700;
  letter-spacing: 0.06em;
  color: #64748b;
  margin-bottom: 8px;
  position: sticky;
  top: 0;
  background: #fff;
  padding: 2px 0 6px;
}
.pkg,
.item {
  display: flex;
  width: 100%;
  text-align: left;
  gap: 8px;
  align-items: center;
  justify-content: space-between;
  padding: 6px 8px;
  margin-bottom: 2px;
  border: 0;
  border-radius: 6px;
  background: transparent;
  color: #334155;
  font-size: 13px;
  cursor: pointer;
}
.pkg:hover,
.item:hover {
  background: #f1f5f9;
}
.pkg.on,
.item.on {
  background: #ccfbf1;
  color: #0f766e;
  font-weight: 600;
}
.pkg em {
  font-style: normal;
  font-size: 11px;
  color: #94a3b8;
}
.cls {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.pkgname {
  flex: 0 0 auto;
  font-size: 11px;
  color: #94a3b8;
}
.run {
  display: flex;
  flex-direction: column;
  gap: 10px;
  max-height: none;
}
.selected {
  font-family: ui-monospace, Consolas, monospace;
  font-size: 12.5px;
  color: #0f172a;
  background: #f8fafc;
  border: 1px dashed #e2e8f0;
  border-radius: 8px;
  padding: 8px 10px;
  word-break: break-all;
}
.field {
  display: flex;
  flex-direction: column;
  gap: 6px;
  font-size: 12px;
  color: #64748b;
}
.field textarea {
  resize: vertical;
  padding: 8px 10px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  font-family: ui-monospace, Consolas, monospace;
  font-size: 12.5px;
  line-height: 1.5;
  outline: none;
  background: #fff;
}
.field textarea:focus {
  border-color: #0f766e;
}
.go {
  padding: 9px 0;
  border: 0;
  border-radius: 8px;
  background: #0f766e;
  color: #fff;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
}
.go:disabled {
  background: #cbd5e1;
  cursor: not-allowed;
}
.meta {
  font-size: 12px;
  color: #64748b;
}
.warn {
  color: #b45309;
}
.err {
  font-size: 12.5px;
  color: #b91c1c;
  background: #fef2f2;
  border: 1px solid #fecaca;
  border-radius: 8px;
  padding: 8px 10px;
}
.console {
  margin: 0;
  min-height: 240px;
  max-height: 52vh;
  overflow: auto;
  background: #0f172a;
  color: #e2e8f0;
  border-radius: 10px;
  padding: 12px;
  font-family: ui-monospace, Consolas, monospace;
  font-size: 12.5px;
  line-height: 1.55;
  white-space: pre-wrap;
  word-break: break-word;
}
</style>
