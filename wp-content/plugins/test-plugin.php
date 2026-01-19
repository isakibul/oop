<?php
/**
 * Plugin name: Test Plugin
 * Description: A simple test plugin for demonstration purposes.
 * Version: 1.0.0
 */

add_filter('the_content', 'test_plugin_modify_content');