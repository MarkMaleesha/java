import Header from "@/components/header"
import LotteryDashboard from "@/components/lottery-dashboard"
import Footer from "@/components/footer"

export const metadata = {
  title: "Lottery Results Dashboard",
  description: "Professional lottery results viewer and tracker",
  viewport: {
    width: "device-width",
    initialScale: 1,
    maximumScale: 1,
  },
}

export default function Home() {
  return (
    <main className="min-h-screen bg-background">
      <Header />
      <LotteryDashboard />
      <Footer />
    </main>
  )
}
