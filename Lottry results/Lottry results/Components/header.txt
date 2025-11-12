"use client"

import { useState } from "react"
import { ChevronDown } from "lucide-react"

export default function FiltersPanel() {
  const [expandedFilter, setExpandedFilter] = useState<string | null>("dateRange")

  const filters = [
    {
      id: "dateRange",
      label: "Date Range",
      options: ["Last 7 Days", "Last 30 Days", "Last 3 Months", "All Time"],
    },
    {
      id: "venue",
      label: "Venue",
      options: ["Main Draw", "Evening Draw", "All"],
    },
    {
      id: "prizeRange",
      label: "Prize Range",
      options: ["$1M - $2M", "$2M - $3M", "$3M+", "All"],
    },
  ]

  return (
    <aside className="lg:col-span-1">
      <div className="bg-surface border border-border rounded-lg p-6 sticky top-24 space-y-4">
        <h3 className="font-bold text-foreground text-lg mb-4">Filters</h3>

        {filters.map((filter) => (
          <div key={filter.id} className="border-b border-border last:border-b-0 pb-4 last:pb-0">
            <button
              onClick={() => setExpandedFilter(expandedFilter === filter.id ? null : filter.id)}
              className="w-full flex items-center justify-between text-foreground font-medium hover:text-primary transition-colors"
            >
              {filter.label}
              <ChevronDown
                className={`w-4 h-4 transition-transform ${expandedFilter === filter.id ? "rotate-180" : ""}`}
              />
            </button>

            {expandedFilter === filter.id && (
              <div className="mt-3 space-y-2">
                {filter.options.map((option) => (
                  <label key={option} className="flex items-center gap-2 cursor-pointer">
                    <input type="checkbox" className="w-4 h-4 rounded border-border bg-background accent-primary" />
                    <span className="text-sm text-muted-foreground hover:text-foreground">{option}</span>
                  </label>
                ))}
              </div>
            )}
          </div>
        ))}

        <button className="w-full mt-4 py-2 px-3 bg-primary text-primary-foreground rounded font-medium hover:bg-primary/90 transition-colors">
          Reset Filters
        </button>
      </div>
    </aside>
  )
}
