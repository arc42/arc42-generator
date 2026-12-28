#!/usr/bin/env groovy

/**
 * run-all.groovy - runs every test script of this directory (tests/test-*.groovy)
 *
 * Started from the repository root (make test). A script passes if it ends with exit code 0; the output
 * of a failed one is printed. Every script creates its own input, so the order does not matter.
 * Exit code 0: all passed, 1: at least one failed or there are no scripts.
 */

def scripts = new File('tests').listFiles()?.findAll { it.name ==~ /test-.+\.groovy/ }?.sort { it.name }
if (!scripts) {
    println "✗ No tests/test-*.groovy found: run this script from the repository root (make test)"
    System.exit(1)
}

def seconds = { long since -> String.format('%.1f', (System.currentTimeMillis() - since) / 1000.0) }
def start = System.currentTimeMillis()
def failed = []

scripts.eachWithIndex { script, index ->
    def name = script.name - 'test-' - '.groovy'
    def scriptStart = System.currentTimeMillis()
    def process = new ProcessBuilder('groovy', script.path).redirectErrorStream(true).start()
    def output = process.inputStream.getText('UTF-8')
    if (process.waitFor() == 0) {
        println "[${index + 1}/${scripts.size()}] ✓ ${name} (${seconds(scriptStart)}s)"
    } else {
        failed << name
        println "[${index + 1}/${scripts.size()}] ✗ ${name} (${seconds(scriptStart)}s), its output:"
        output.eachLine { println "    ${it}" }
    }
}

println ""
if (failed) {
    println "✗ ${failed.size()} of ${scripts.size()} test scripts failed: ${failed.join(', ')} (${seconds(start)}s). One alone: make test-${failed[0]}"
    System.exit(1)
}
println "✓ All ${scripts.size()} test scripts passed (${seconds(start)}s)"
