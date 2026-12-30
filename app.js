const colors = {
  "Bubble Sort": "#357fa5",
  "Quick Sort": "#e28a48",
  "Linear Search": "#357fa5",
  "Interpolation Search": "#e28a48"
};

const numberFormat = new Intl.NumberFormat("id-ID");
let sortingRows = [];
let searchingRows = [];
let activeCondition = "Random";
let activeSearchPosition = "Awal";

function parseCsvRow(line) {
  const fields = [];
  let field = "";
  let quoted = false;

  for (let index = 0; index < line.length; index += 1) {
    const character = line[index];
    if (character === '"') {
      if (quoted && line[index + 1] === '"') {
        field += '"';
        index += 1;
      } else {
        quoted = !quoted;
      }
    } else if (character === "," && !quoted) {
      fields.push(field);
      field = "";
    } else {
      field += character;
    }
  }

  fields.push(field);
  return fields;
}

function parseCsv(text) {
  const lines = text.trim().split(/\r?\n/).filter(Boolean);
  if (lines.length < 2) {
    throw new Error("File CSV tidak berisi data.");
  }

  const headers = parseCsvRow(lines[0]);
  return lines.slice(1).map((line) => {
    const values = parseCsvRow(line);
    return Object.fromEntries(headers.map((header, index) => [header, values[index] ?? ""]));
  });
}

async function loadCsv(path) {
  const response = await fetch(path);
  if (!response.ok) {
    throw new Error(`Tidak dapat memuat ${path} (HTTP ${response.status}).`);
  }
  return parseCsv(await response.text());
}

function formatNumber(value) {
  return numberFormat.format(Math.round(value));
}

function shortNumber(value) {
  if (value >= 1_000_000) return `${(value / 1_000_000).toLocaleString("id-ID", { maximumFractionDigits: 1 })} jt`;
  if (value >= 1_000) return `${(value / 1_000).toLocaleString("id-ID", { maximumFractionDigits: 1 })} rb`;
  return formatNumber(value);
}

function makeLegend(elementId, series) {
  const container = document.getElementById(elementId);
  container.replaceChildren(...series.map(({ name }) => {
    const item = document.createElement("span");
    item.className = "legend-item";
    const swatch = document.createElement("i");
    swatch.className = "legend-swatch";
    swatch.style.backgroundColor = colors[name];
    const label = document.createElement("span");
    label.textContent = name;
    item.append(swatch, label);
    return item;
  }));
}

function renderLineChart(elementId, labels, series, options = {}) {
  const mount = document.getElementById(elementId);
  const width = 680;
  const height = 248;
  const margin = { top: 18, right: 20, bottom: 43, left: 67 };
  const plotWidth = width - margin.left - margin.right;
  const plotHeight = height - margin.top - margin.bottom;
  const rawValues = series.flatMap(({ values }) => values);
  const maxValue = Math.max(...rawValues, 1);
  const logarithmic = options.logarithmic === true;
  const scale = (value) => logarithmic
    ? Math.log10(value + 1) / Math.log10(maxValue + 1)
    : value / maxValue;
  const xPosition = (index) => margin.left + (labels.length === 1 ? plotWidth / 2 : index * plotWidth / (labels.length - 1));
  const yPosition = (value) => margin.top + plotHeight * (1 - scale(value));
  let grid = "";

  if (logarithmic) {
    const ticks = [0];
    for (let tick = 1; tick <= maxValue; tick *= 10) ticks.push(tick);
    if (ticks[ticks.length - 1] < maxValue) ticks.push(maxValue);
    for (const tick of ticks) {
      const y = yPosition(tick);
      grid += `<line x1="${margin.left}" y1="${y}" x2="${width - margin.right}" y2="${y}" class="chart-gridline"/>`;
      grid += `<text x="${margin.left - 10}" y="${y + 3}" text-anchor="end" class="chart-axis-label">${shortNumber(tick)}</text>`;
    }
  } else {
    for (let step = 0; step <= 4; step += 1) {
      const value = maxValue * step / 4;
      const y = yPosition(value);
      grid += `<line x1="${margin.left}" y1="${y}" x2="${width - margin.right}" y2="${y}" class="chart-gridline"/>`;
      grid += `<text x="${margin.left - 10}" y="${y + 3}" text-anchor="end" class="chart-axis-label">${shortNumber(value)}</text>`;
    }
  }

  const xLabels = labels.map((label, index) => {
    const x = xPosition(index);
    return `<text x="${x}" y="${height - 12}" text-anchor="middle" class="chart-axis-label">${label}</text>`;
  }).join("");

  const plottedSeries = series.map(({ name, values }) => {
    const points = values.map((value, index) => `${xPosition(index)},${yPosition(value)}`).join(" ");
    const markers = values.map((value, index) => {
      const x = xPosition(index);
      const y = yPosition(value);
      return `<circle cx="${x}" cy="${y}" r="4.5" fill="${colors[name]}" class="chart-marker"><title>${name}: ${formatNumber(value)} ${options.unit ?? ""}</title></circle>`;
    }).join("");
    return `<polyline points="${points}" fill="none" stroke="${colors[name]}" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"/>${markers}`;
  }).join("");

  const scaleDescription = logarithmic ? " dengan skala logaritmik" : "";
  mount.innerHTML = `<svg viewBox="0 0 ${width} ${height}" role="img" aria-label="${options.title}${scaleDescription}">
    <title>${options.title}${scaleDescription}</title>
    ${grid}${plottedSeries}${xLabels}
  </svg>`;
  makeLegend(options.legendId, series);
}

function addTableRow(body, cells, className = "") {
  const row = document.createElement("tr");
  if (className) row.className = className;
  cells.forEach((value, index) => {
    const cell = document.createElement(index === 0 ? "th" : "td");
    if (index === 0) cell.scope = "row";
    cell.textContent = value;
    row.append(cell);
  });
  body.append(row);
}

function renderSorting(condition) {
  activeCondition = condition;
  const rows = sortingRows
    .filter((row) => row.Kondisi === condition)
    .sort((left, right) => Number(left.Ukuran) - Number(right.Ukuran));
  const sizes = [...new Set(rows.map((row) => Number(row.Ukuran)))];
  const algorithms = ["Bubble Sort", "Quick Sort"];
  const seriesFor = (field) => algorithms.map((name) => ({
    name,
    values: sizes.map((size) => Number(rows.find((row) => row.Algoritma === name && Number(row.Ukuran) === size)?.[field] ?? 0))
  }));
  const sizeLabels = sizes.map(formatNumber);

  renderLineChart("sort-time-chart", sizeLabels, seriesFor("RataRataWaktuNs"), {
    title: `Waktu sorting pada data ${condition}`,
    unit: "ns",
    legendId: "sort-time-legend"
  });
  renderLineChart("sort-comparisons-chart", sizeLabels, seriesFor("Perbandingan"), {
    title: `Jumlah perbandingan sorting pada data ${condition}`,
    unit: "perbandingan",
    legendId: "sort-comparisons-legend"
  });

  const tableBody = document.getElementById("sorting-table-body");
  tableBody.replaceChildren();
  rows.forEach((row) => addTableRow(tableBody, [
    row.Algoritma,
    formatNumber(Number(row.Ukuran)),
    `${formatNumber(Number(row.RataRataWaktuNs))} ns`,
    formatNumber(Number(row.Perbandingan))
  ]));
  document.getElementById("sorting-condition-note").textContent = `Kondisi input: ${condition === "Random" ? "acak" : condition === "Ascending" ? "terurut naik" : "terurut terbalik"}. Waktu bisa berubah bergantung perangkat dan kondisi JIT.`;
  document.querySelectorAll("[data-condition]").forEach((button) => {
    button.setAttribute("aria-pressed", String(button.dataset.condition === condition));
  });
}

function renderSearching(position = activeSearchPosition) {
  activeSearchPosition = position;
  const rows = searchingRows
    .filter((row) => row.PosisiTarget === position)
    .sort((left, right) => Number(left.Ukuran) - Number(right.Ukuran));
  const sizes = [...new Set(rows.map((row) => Number(row.Ukuran)))];
  const algorithms = ["Linear Search", "Interpolation Search"];
  const seriesFor = (field) => algorithms.map((name) => ({
    name,
    values: sizes.map((size) => Number(rows.find((row) => row.Algoritma === name && Number(row.Ukuran) === size)?.[field] ?? 0))
  }));
  const sizeLabels = sizes.map(formatNumber);

  renderLineChart("search-time-chart", sizeLabels, seriesFor("RataRataWaktuNs"), {
    title: `Waktu searching dengan target ${position.toLowerCase()}`,
    unit: "ns",
    logarithmic: true,
    legendId: "search-time-legend"
  });
  renderLineChart("search-comparisons-chart", sizeLabels, seriesFor("Perbandingan"), {
    title: `Jumlah perbandingan searching dengan target ${position.toLowerCase()}`,
    unit: "perbandingan",
    logarithmic: true,
    legendId: "search-comparisons-legend"
  });

  const tableBody = document.getElementById("searching-table-body");
  tableBody.replaceChildren();
  rows.forEach((row) => addTableRow(tableBody, [
    row.Algoritma,
    formatNumber(Number(row.Ukuran)),
    formatNumber(Number(row.NilaiTarget)),
    Number(row.IndeksDitemukan) < 0 ? "Tidak ditemukan" : formatNumber(Number(row.IndeksDitemukan)),
    `${formatNumber(Number(row.RataRataWaktuNs))} ns`,
    formatNumber(Number(row.Perbandingan))
  ]));
  document.getElementById("search-table-position").textContent = position.toUpperCase();
  document.querySelectorAll("[data-search-position]").forEach((button) => {
    button.setAttribute("aria-pressed", String(button.dataset.searchPosition === position));
  });
}

function showStatus(message, isError = false) {
  const status = document.getElementById("data-status");
  status.textContent = message;
  status.classList.toggle("is-error", isError);
  status.classList.add("is-visible");
  if (!isError) {
    window.setTimeout(() => status.classList.remove("is-visible"), 2400);
  }
}

async function initializeDashboard() {
  try {
    [sortingRows, searchingRows] = await Promise.all([
      loadCsv("results/hasil_sorting_kelompok8.csv"),
      loadCsv("results/hasil_searching_kelompok8.csv")
    ]);
    if (!sortingRows.length || !searchingRows.length) {
      throw new Error("Data eksperimen belum lengkap.");
    }
    if (!searchingRows.every((row) => "NilaiTarget" in row && "IndeksDitemukan" in row)) {
      throw new Error("CSV searching perlu dibuat ulang agar memuat nilai target dan indeks hasil.");
    }

    renderSorting(activeCondition);
    renderSearching();

    const largestSize = Math.max(...sortingRows.map((row) => Number(row.Ukuran)));
    const bubble = sortingRows.find((row) => row.Kondisi === "Random" && row.Algoritma === "Bubble Sort" && Number(row.Ukuran) === largestSize);
    const quick = sortingRows.find((row) => row.Kondisi === "Random" && row.Algoritma === "Quick Sort" && Number(row.Ukuran) === largestSize);
    document.getElementById("metric-dataset").textContent = formatNumber(largestSize);
    if (bubble && quick && Number(quick.RataRataWaktuNs) > 0) {
      const speedup = Number(bubble.RataRataWaktuNs) / Number(quick.RataRataWaktuNs);
      document.getElementById("hero-speedup").textContent = `${speedup.toLocaleString("id-ID", { maximumFractionDigits: 1 })}× lebih cepat`;
    }
    showStatus("Data eksperimen berhasil dimuat.");
  } catch (error) {
    showStatus(`Gagal memuat data eksperimen: ${error.message}`, true);
    document.querySelectorAll(".chart-loading").forEach((placeholder) => {
      placeholder.textContent = "Grafik belum tersedia. Periksa file CSV di folder results/.";
    });
  }
}

document.querySelectorAll("[data-condition]").forEach((button) => {
  button.addEventListener("click", () => {
    if (sortingRows.length) renderSorting(button.dataset.condition);
  });
});

document.querySelectorAll("[data-search-position]").forEach((button) => {
  button.addEventListener("click", () => {
    if (searchingRows.length) renderSearching(button.dataset.searchPosition);
  });
});

initializeDashboard();
