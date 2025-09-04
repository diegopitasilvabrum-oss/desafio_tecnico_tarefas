
-- a) Salesperson sem pedidos com Samsonic
SELECT s.Name
FROM Salesperson s
WHERE s.ID NOT IN (
    SELECT o.salesperson_id
    FROM Orders o
    JOIN Customer c ON o.customer_id = c.ID
    WHERE c.Name = 'Samsonic'
);

-- b) Atualizar nomes de vendedores com 2+ pedidos (sufixar '*')
UPDATE Salesperson
SET Name = Name || '*'
WHERE ID IN (
    SELECT salesperson_id
    FROM Orders
    GROUP BY salesperson_id
    HAVING COUNT(*) >= 2
);

-- c) Deletar vendedores que venderam para a cidade de Jackson
DELETE FROM Salesperson
WHERE ID IN (
    SELECT DISTINCT o.salesperson_id
    FROM Orders o
    JOIN Customer c ON o.customer_id = c.ID
    WHERE c.City = 'Jackson'
);

-- d) Total de vendas por vendedor (inclui zero)
SELECT s.Name, COALESCE(SUM(o.Amount), 0) AS total_vendas
FROM Salesperson s
LEFT JOIN Orders o ON s.ID = o.salesperson_id
GROUP BY s.Name
ORDER BY s.Name;
