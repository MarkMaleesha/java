"use client"

import ResultCard from "./result-card"

interface ResultsGridProps {
  selectedLottery: string
  searchTerm: string
}

export default function ResultsGrid({ selectedLottery, searchTerm }: ResultsGridProps) {
  // Mock data - replace with actual API calls to Java backend
  const mockResults = [
    {
      id: 1,
      drawDate: "2025-11-12",
      numbers: ["12", "35", "48", "61", "74", "89"],
      bonus: "15",
      venue: "Main Draw",
      prize: "$2,500,000",
    },
    {
      id: 2,
      drawDate: "2025-11-11",
      numbers: ["23", "41", "56", "67", "82", "91"],
      bonus: "28",
      venue: "Evening Draw",
      prize: "$1,800,000",
    },
    {
      id: 3,
      drawDate: "2025-11-10",
      numbers: ["08", "19", "33", "52", "71", "86"],
      bonus: "42",
      venue: "Main Draw",
      prize: "$3,100,000",
    },
    {
      id: 4,
      drawDate: "2025-11-09",
      numbers: ["14", "29", "44", "59", "73", "87"],
      bonus: "31",
      venue: "Evening Draw",
      prize: "$2,200,000",
    },
  ]

  const filteredResults = mockResults.filter(
    (result) => result.numbers.some((num) => num.includes(searchTerm)) || result.drawDate.includes(searchTerm),
  )

  return (
    <div className="space-y-4">
      <h2 className="text-2xl font-bold text-foreground mb-6">
        {selectedLottery === "jayoda" ? "Jayoda Results" : "Jovisetha Results"}
      </h2>

      {filteredResults.length > 0 ? (
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {filteredResults.map((result) => (
            <ResultCard key={result.id} result={result} />
          ))}
        </div>
      ) : (
        <div className="text-center py-12 bg-surface rounded-lg border border-border">
          <p className="text-muted-foreground">No results found matching your search.</p>
        </div>
      )}
    </div>
  )
}
