package com.haisnap.spatialmidi.data.repository

import com.haisnap.spatialmidi.domain.model.DrumPad
import com.haisnap.spatialmidi.domain.model.InstrumentId
import com.haisnap.spatialmidi.domain.model.InstrumentPreset

class DefaultPerformanceRepository : PerformanceRepository {
    override fun instruments(): List<InstrumentPreset> = listOf(
        InstrumentPreset(InstrumentId.STUDIO_GRAND, "Studio Grand", "Bright piano"),
        InstrumentPreset(InstrumentId.FELT_KEYS, "Felt Keys", "Soft piano"),
        InstrumentPreset(InstrumentId.ELECTRIC_73, "Electric 73", "Electric piano"),
        InstrumentPreset(InstrumentId.DRAWBAR_888, "Drawbar 888", "Organ"),
        InstrumentPreset(InstrumentId.MIDNIGHT_BASS, "Midnight Bass", "Synth bass"),
        InstrumentPreset(InstrumentId.GLASS_BELL, "Glass Bell", "Glockenspiel"),
    )

    override fun drums(): List<DrumPad> = listOf(
        DrumPad(0, "Kick", "KICK"),
        DrumPad(1, "Snare", "SNARE"),
        DrumPad(2, "Closed hi-hat", "CLOSED HAT"),
        DrumPad(3, "Open hi-hat", "OPEN HAT"),
        DrumPad(4, "Clap", "CLAP"),
        DrumPad(5, "Ride cymbal", "RIDE"),
        DrumPad(6, "Low tom", "LOW TOM"),
        DrumPad(7, "High tom", "HIGH TOM"),
    )
}
