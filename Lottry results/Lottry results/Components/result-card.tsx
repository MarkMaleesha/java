"use client"

import { Calendar, MapPin, Trophy } from "lucide-react"

interface ResultCardProps {
  result: {
    id: number
    drawDate: string
    numbers: string[]
    bonus: string
    venue: string
    prize: string
  }
}

export default function ResultCard({ result }: ResultCardProps) {
  return (
    <div className="bg-surface border border-border rounded-lg p-6 hover:shadow-lg transition-shadow">
      {/* Header */}
      <div className="flex justify-between items-start mb-4 pb-4 border-b border-border">
        <div>
          <div className="flex items-center gap-2 text-muted-foreground text-sm mb-1">
            <Calendar className="w-4 h-4" />
            {new Date(result.drawDate).toLocaleDateString("en-US", {
              weekday: "long",
              year: "numeric",
              month: "short",
              day: "numeric",
            })}
          </div>
          <div className="flex items-center gap-2 text-muted-foreground text-sm">
            <MapPin className="w-4 h-4" />
            {result.venue}
          </div>
        </div>
        <div className="text-right">
          <div className="flex items-center gap-1 text-accent mb-1">
            <Trophy className="w-4 h-4" />
            <span className="font-bold text-lg">{result.prize}</span>
          </div>
        </div>
      </div>

      {/* Numbers */}
      <div className="mb-4">
        <p className="text-sm font-medium text-muted-foreground mb-2">Winning Numbers</p>
        <div className="flex flex-wrap gap-2 mb-3">
          {result.numbers.map((number, idx) => (
            <div
              key={idx}
              className="w-10 h-10 bg-primary text-primary-foreground rounded-full flex items-center justify-center font-bold text-sm"
            >
              {number}
            </div>
          ))}
        </div>
        <div className="flex items-center gap-2">
          <span className="text-xs text-muted-foreground">Bonus:</span>
          <div className="w-8 h-8 bg-secondary text-foreground rounded-full flex items-center justify-center font-bold text-xs">
            {result.bonus}
          </div>
        </div>
      </div>

      {/* Footer */}
      <button className="w-full py-2 px-3 bg-primary/10 text-primary rounded hover:bg-primary/20 transition-colors text-sm font-medium">
        View Details
      </button>
    </div>
  )
}
