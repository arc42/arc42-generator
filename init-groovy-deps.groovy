#!/usr/bin/env groovy

@Grab('org.asciidoctor:asciidoctorj:2.5.10')
@Grab('org.asciidoctor:asciidoctorj-diagram:2.2.14')
@Grab('org.asciidoctor:asciidoctorj-pdf:2.3.27')

import org.asciidoctor.Asciidoctor

println("==> Pre-downloading Groovy dependencies...")
println("✓ AsciidoctorJ 2.5.10")
println("✓ AsciidoctorJ Diagram 2.2.14")
println("✓ AsciidoctorJ PDF 2.3.27")
println("")
println("Dependencies cached successfully in Groovy Grape cache")
println("Location: ~/.groovy/grapes (or GROOVY_HOME/grapes)")
