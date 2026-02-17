import { jsPDF } from 'jspdf'

interface SectionData {
  [key: string]: string | number | boolean | string[]
}

interface ExportData {
  driver: SectionData
  vehicle: SectionData
  tariff: SectionData
}

/**
 * Composable: useExportPdf
 *
 * Vue.js Concepts Demonstrated:
 * ─────────────────────────────
 * - Composable for non-UI logic (PDF generation).
 * - External library integration (jsPDF).
 * - Blob/download pattern for file export.
 */
export function useExportPdf() {
  function downloadPdf(data: ExportData) {
    const doc = new jsPDF()
    let y = 20

    doc.setFontSize(18)
    doc.text('Versicherungsantrag - Zusammenfassung', 14, y)
    y += 12

    const sections: { title: string; entries: SectionData }[] = [
      { title: 'Fahrer', entries: data.driver },
      { title: 'Fahrzeug', entries: data.vehicle },
      { title: 'Tarif', entries: data.tariff },
    ]

    for (const section of sections) {
      doc.setFontSize(14)
      doc.setFont('helvetica', 'bold')
      doc.text(section.title, 14, y)
      y += 8

      doc.setFontSize(10)
      doc.setFont('helvetica', 'normal')

      for (const [label, value] of Object.entries(section.entries)) {
        const displayValue = formatValue(value)
        if (!displayValue) continue

        if (y > 270) {
          doc.addPage()
          y = 20
        }

        doc.text(`${label}: ${displayValue}`, 18, y)
        y += 6
      }

      y += 6
    }

    doc.save('versicherungsantrag.pdf')
  }

  function formatValue(value: string | number | boolean | string[]): string {
    if (Array.isArray(value)) return value.length > 0 ? value.join(', ') : ''
    if (typeof value === 'boolean') return value ? 'Ja' : ''
    if (typeof value === 'number') return value > 0 ? String(value) : ''
    return value || ''
  }

  return { downloadPdf }
}
