"use client"

import { useState } from "react"
import { Search, RefreshCw } from "lucide-react"
import ResultsGrid from "./results-grid"
import FiltersPanel from "./filters-panel"

export default function LotteryDashboard() {
  const [selectedLottery, setSelectedLottery] = useState<string>("jayoda")
  const [searchTerm, setSearchTerm] = useState("")
  const [isLoading, setIsLoading] = useState(false)

  const lotteries = [
    { id: "jayoda", name: "Jayoda", icon: "🎲" },
    { id: "jovisetha", name: "Jovisetha", icon: "🎰" },
  ]

  const handleRefresh = () => {
    setIsLoading(true)
    // Simulated API call - replace with actual backend call
    setTimeout(() => setIsLoading(false), 2000)
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-background via-background to-secondary/5 py-8">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        {/* Controls Section */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-8">
          {/* Search */}
          <div className="relative">
            <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 w-5 h-5 text-muted-foreground" />
            <input
              type="text"
              placeholder="Search results..."
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              className="w-full pl-10 pr-4 py-3 bg-surface border border-border rounded-lg text-foreground placeholder-muted-foreground focus:outline-none focus:ring-2 focus:ring-primary"
            />
          </div>

          {/* Actions */}
          <div className="flex gap-2">
            <button
              onClick={handleRefresh}
              disabled={isLoading}
              className="flex items-center gap-2 px-4 py-3 bg-primary text-primary-foreground rounded-lg hover:bg-primary/90 disabled:opacity-50 font-medium"
            >
              <RefreshCw className={`w-4 h-4 ${isLoading ? "animate-spin" : ""}`} />
              Refresh
            </button>
          </div>
        </div>

        {/* Lottery Selection */}
        <div className="flex gap-3 mb-8">
          {lotteries.map((lottery) => (
            <button
              key={lottery.id}
              onClick={() => setSelectedLottery(lottery.id)}
              className={`px-6 py-3 rounded-lg font-medium transition-all ${
                selectedLottery === lottery.id
                  ? "bg-primary text-primary-foreground shadow-lg"
                  : "bg-surface border border-border text-foreground hover:bg-surface/80"
              }`}
            >
              <span className="mr-2">{lottery.icon}</span>
              {lottery.name}
            </button>
          ))}
        </div>

        {/* Main Content Grid */}
        <div className="grid grid-cols-1 lg:grid-cols-4 gap-6">
          {/* Filters Sidebar */}
          <FiltersPanel />

          {/* Results */}
          <div className="lg:col-span-3">
            <ResultsGrid selectedLottery={selectedLottery} searchTerm={searchTerm} />
          </div>
        </div>
      </div>
    </div>
  )
}
