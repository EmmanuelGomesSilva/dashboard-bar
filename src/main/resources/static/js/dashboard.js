// =============== Config global do Chart.js ===============
Chart.defaults.color = "#c9c9ff";
Chart.defaults.font.family = "Poppins";
Chart.defaults.borderColor = "rgba(255,255,255,0.1)";

// Função de gradiente
function createGradient(ctx, c1, c2) {
    const g = ctx.createLinearGradient(0, 0, 0, 350);
    g.addColorStop(0, c1);
    g.addColorStop(1, c2);
    return g;
}

// =============== Faturamento Mensal ===============
const ctx1 = document.getElementById("faturamentoChart").getContext("2d");
const gradient1 = createGradient(ctx1, "rgba(167,112,239,0.7)", "rgba(76,110,245,0.1)");

new Chart(ctx1, {
    type: "line",
    data: {
        labels: ["Jan", "Fev", "Mar", "Abr", "Mai", "Jun"],
        datasets: [{
            label: "Faturamento (R$)",
            data: [8000, 12000, 9000, 15000, 18000, 23000],
            borderColor: "#a770ef",
            backgroundColor: gradient1,
            borderWidth: 3,
            tension: 0.4,
            fill: true
        }]
    },
    options: { plugins: { legend: { display: false } } }
});

// =============== Mesas Ocupadas ===============
const ctx2 = document.getElementById("mesasChart").getContext("2d");
const gradient2 = createGradient(ctx2, "rgba(76,110,245,0.7)", "rgba(167,112,239,0.2)");

new Chart(ctx2, {
    type: "bar",
    data: {
        labels: ["Seg", "Ter", "Qua", "Qui", "Sex", "Sab", "Dom"],
        datasets: [{
            label: "Mesas",
            data: [12, 10, 14, 18, 22, 30, 25],
            backgroundColor: gradient2,
            borderRadius: 12
        }]
    },
    options: { plugins: { legend: { display: false } } }
});

// =============== Vendas por Categoria ===============
const ctx3 = document.getElementById("vendasChart").getContext("2d");

new Chart(ctx3, {
    type: "doughnut",
    data: {
        labels: ["Drinks", "Petiscos", "Combos VIP", "Cervejas"],
        datasets: [{
            data: [35, 25, 20, 20],
            backgroundColor: [
                "rgba(167,112,239,0.9)",
                "rgba(76,110,245,0.9)",
                "rgba(116,185,255,0.9)",
                "rgba(162,155,254,0.9)"
            ],
            borderWidth: 2,
            borderColor: "#0f1226"
        }]
    }
});
