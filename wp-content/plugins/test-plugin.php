<?php
/**
 * Plugin name: Test Plugin
 * Description: A simple test plugin for demonstration purposes.
 * Version: 1.0.0
 */

add_filter('the_content', 'test_plugin_modify_content');

function test_plugin_modify_content($content) {
    return $content . '<p>This content was modified using Test Plugin for test purpose.</p>';
}