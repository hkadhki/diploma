# Настройки
$namespace = "observability"
$alloyLabel = "app=alloy"
$prometheusSvc = "prometheus-kube-prometheus-prometheus"
$lokiSvc = "loki"
$tempoSvc = "tempo"

Write-Host "`n=== 1. Проверка Alloy метрик (локальный endpoint) ===" -ForegroundColor Cyan

try {
    $metrics = Invoke-RestMethod -Uri "http://127.0.0.1:12345/metrics"
    if ($metrics) {
        Write-Host "✅ Метрики Alloy доступны локально!"
        Write-Host "Пример метрики:" -ForegroundColor Yellow
        Write-Host ($metrics | Select-String "alloy_build_info").Line
    }
} catch {
    Write-Host "❌ Не удалось получить метрики Alloy локально" -ForegroundColor Red
}

Write-Host "`n=== 2. Проверка подов Alloy ===" -ForegroundColor Cyan
kubectl get pods -n $namespace -l $alloyLabel

Write-Host "`n=== 3. Проверка логов Alloy (последние 10 строк) ===" -ForegroundColor Cyan
kubectl logs -n $namespace -l $alloyLabel --tail=10

Write-Host "`n=== 4. Проверка метрик в Prometheus ===" -ForegroundColor Cyan
Write-Host "Проксируйте порт Prometheus: `kubectl port-forward svc/$prometheusSvc 9090 -n $namespace`"
Write-Host "Затем в браузере откройте http://localhost:9090/graph и выполните запрос: alloy_build_info"

Write-Host "`n=== 5. Проверка логов в Loki ===" -ForegroundColor Cyan
Write-Host "Проксируйте порт Loki: `kubectl port-forward svc/$lokiSvc 3100 -n $namespace`"
Write-Host "В Grafana → Explore → Loki выполните запрос: {app='alloy'}"

Write-Host "`n=== 6. Проверка трейсов в Tempo ===" -ForegroundColor Cyan
Write-Host "Проксируйте порты Alloy OTLP: `kubectl port-forward svc/alloy 4317:4317 4318:4318 -n $namespace`"
Write-Host "Проксируйте порт Tempo: `kubectl port-forward svc/$tempoSvc 3200:3200 -n $namespace`"
Write-Host "В Grafana → Tempo можно искать тестовые трейсы"

Write-Host "`n✅ Проверка завершена. Метрики, логи и трейсы должны быть доступны через соответствующие сервисы." -ForegroundColor Green
