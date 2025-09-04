
    # Q5 BATCH

    ## Pergunta
    5. Describe the steps you would take to diagnose and improve the performance of a batch process that interacts with a database and an FTP server. Explain how you would identify bottlenecks, optimize database queries, improve logic execution, and enhance file transfer efficiency. Provide examples of tools or techniques you would use during the analysis.

    ## Resposta
    **Passos**:
1. Identificar gargalos (logs, métricas, profiler).
2. DB: `EXPLAIN`, índices, batch statements.
3. Lógica: paralelismo, thread pool, evitar N+1 queries.
4. FTP: compressão, reuso de conexão.
5. Ferramentas: VisualVM, Prometheus/Grafana, JMeter, Datagod,Metrics.

existem muitas ferramentas que podem ser utilizadas segue detalhe de algumas.



