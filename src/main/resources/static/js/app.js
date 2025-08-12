// Task Manager - Modern Interactive JavaScript
$(document).ready(function() {
    'use strict';
    
    // Initialize Modern Theme Features
    initializeTheme();
    initializeAnimations();
    initializeInteractions();
    initializeAccessibility();
    
    function initializeTheme() {
        // Add staggered animation to elements
        animateElementsOnLoad();
        
        // Setup theme transitions
        setupThemeTransitions();
    }
    
    function animateElementsOnLoad() {
        // Staggered animation for cards
        $('.stats-card, .task-card').each(function(index) {
            $(this).css({
                'opacity': '0',
                'transform': 'translateY(20px)'
            }).delay(index * 100).animate({
                'opacity': '1'
            }, 600).css('transform', 'translateY(0)');
        });
        
        // Animate sidebar navigation items
        $('.nav-link').each(function(index) {
            $(this).css({
                'opacity': '0',
                'transform': 'translateX(-20px)'
            }).delay(index * 50).animate({
                'opacity': '1'
            }, 400).css('transform', 'translateX(0)');
        });
    }
    
    function setupThemeTransitions() {
        // Add smooth transitions to specific interactive elements instead of all elements
        $('.btn, .task-card, .stats-card, .nav-link, .form-control, .form-select, .search-container').css('transition', 'all 0.3s cubic-bezier(0.25, 1, 0.5, 1)');
    }
    
    function initializeAnimations() {
        // Enhanced hover effects for task cards
        $('.task-card').hover(
            function() {
                $(this).addClass('task-card-hover');
                // Add subtle glow effect
                $(this).css({
                    'box-shadow': '0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 8px 10px -6px rgba(0, 0, 0, 0.1), 0 0 0 1px rgba(59, 130, 246, 0.1)',
                    'transform': 'translateY(-8px) scale(1.01)'
                });
            },
            function() {
                $(this).removeClass('task-card-hover');
                $(this).css({
                    'box-shadow': '',
                    'transform': ''
                });
            }
        );
        
        // Stats card animations
        $('.stats-card').hover(
            function() {
                $(this).css({
                    'transform': 'translateY(-12px) scale(1.02)',
                    'box-shadow': '0 25px 50px -12px rgba(0, 0, 0, 0.25)'
                });
            },
            function() {
                $(this).css({
                    'transform': '',
                    'box-shadow': ''
                });
            }
        );
        
        // Button ripple effect
        $('.btn').on('click', function(e) {
            const button = $(this);
            const rect = this.getBoundingClientRect();
            const ripple = $('<span class="ripple"></span>');
            
            const size = Math.max(rect.width, rect.height);
            const x = e.clientX - rect.left - size / 2;
            const y = e.clientY - rect.top - size / 2;
            
            ripple.css({
                width: size,
                height: size,
                left: x,
                top: y
            });
            
            button.append(ripple);
            
            setTimeout(() => {
                ripple.remove();
            }, 600);
        });
    }
    
    function initializeInteractions() {
        // Enhanced form interactions
        setupFormEnhancements();
        setupSearchEnhancements();
        setupTaskInteractions();
        setupNotifications();
        setupSimpleTaskForm();
    }
    
    function setupFormEnhancements() {
        // Modern form validation with real-time feedback
        $('.form-control, .form-select').on('focus', function() {
            $(this).closest('.form-group, .col-md-6, .col-md-4, .col-md-3').addClass('focused');
            $(this).css({
                'transform': 'translateY(-2px)',
                'box-shadow': '0 10px 15px -3px rgba(59, 130, 246, 0.15), 0 4px 6px -4px rgba(59, 130, 246, 0.15)'
            });
        }).on('blur', function() {
            $(this).closest('.form-group, .col-md-6, .col-md-4, .col-md-3').removeClass('focused');
            $(this).css({
                'transform': '',
                'box-shadow': ''
            });
        });
        
        // Real-time validation feedback
        $('.form-control').on('input', function() {
            const input = $(this);
            const value = input.val().trim();
            
            if (value.length > 0) {
                input.addClass('has-content').css('border-color', '#10B981');
            } else {
                input.removeClass('has-content').css('border-color', '');
            }
        });
        
        // Enhanced form submission
        $('form').on('submit', function(e) {
            const form = $(this);
            const submitBtn = form.find('button[type="submit"]');
            const originalText = submitBtn.html();
            const isSearchButton = submitBtn.hasClass('btn-google') && submitBtn.closest('.search-container').length > 0;
            
            // Add loading state
            submitBtn.prop('disabled', true)
                    .html('<i class="fas fa-spinner fa-spin"></i>')
                    .css({
                        'background': 'linear-gradient(135deg, #94A3B8, #64748B)',
                        'transform': 'scale(0.98)'
                    });
            
            // Simulate processing (remove this for real implementation)
            setTimeout(() => {
                submitBtn.prop('disabled', false)
                        .css({
                            'background': '',
                            'transform': ''
                        });
                
                // Restore original content, but for search button keep only the icon
                if (isSearchButton) {
                    submitBtn.html('<i class="fas fa-search"></i>');
                } else {
                    submitBtn.html(originalText);
                }
            }, 1500);
        });
    }
    
    function setupSearchEnhancements() {
        // Enhanced search with real-time visual feedback
        $('.search-box').on('input', function() {
            const searchValue = $(this).val();
            const searchContainer = $(this).closest('.search-container');
            
            if (searchValue.length > 2) {
                searchContainer.addClass('active-search').css({
                    'border-color': '#3B82F6',
                    'box-shadow': '0 10px 15px -3px rgba(59, 130, 246, 0.15)',
                    'transform': 'translateY(-2px)'
                });
            } else {
                searchContainer.removeClass('active-search').css({
                    'border-color': '',
                    'box-shadow': '',
                    'transform': ''
                });
            }
        });
        
        // Search autocomplete effect
        $('.search-box').on('keyup', debounce(function() {
            const query = $(this).val();
            if (query.length > 1) {
                // Add search suggestions (placeholder for future implementation)
                console.log('Searching for:', query);
            }
        }, 300));
    }
    
    function setupTaskInteractions() {
        // Enhanced task completion animation
        $('.task-check-btn').on('click', function(e) {
            e.preventDefault();
            const button = $(this);
            const taskCard = button.closest('.task-card');
            const form = button.closest('form');
            
            // Animate the task completion
            button.html('<i class="fas fa-spinner fa-spin"></i>')
                  .css('background', 'linear-gradient(135deg, #10B981, #059669)');
            
            taskCard.css({
                'transform': 'scale(0.98)',
                'opacity': '0.8'
            });
            
            setTimeout(() => {
                taskCard.addClass('completed-animation');
                form.submit();
            }, 500);
        });
        
        // Star button enhanced animation
        $('.star-btn').on('click', function(e) {
            e.preventDefault();
            const button = $(this);
            const form = button.closest('form');
            
            // Create star burst animation
            button.css({
                'transform': 'scale(1.3) rotate(72deg)',
                'color': '#F59E0B'
            });
            
            setTimeout(() => {
                button.css({
                    'transform': 'scale(1) rotate(0deg)'
                });
                form.submit();
            }, 400);
        });
        
        // Priority badge interactions
        $('.priority-badge, .status-badge').hover(
            function() {
                $(this).css({
                    'transform': 'scale(1.1)',
                    'box-shadow': '0 4px 6px -1px rgba(0, 0, 0, 0.1)'
                });
            },
            function() {
                $(this).css({
                    'transform': '',
                    'box-shadow': ''
                });
            }
        );
    }
    
    function setupNotifications() {
        // Auto-dismiss alerts with smooth animation
        setTimeout(() => {
            $('.alert').each(function(index) {
                const alert = $(this);
                setTimeout(() => {
                    alert.css({
                        'transform': 'translateX(100%)',
                        'opacity': '0'
                    });
                    setTimeout(() => {
                        alert.slideUp(400, function() {
                            $(this).remove();
                        });
                    }, 300);
                }, index * 200);
            });
        }, 4000);
        
        // Welcome message for new users
        if ($('.task-card').length === 0 && !localStorage.getItem('welcomed')) {
            localStorage.setItem('welcomed', 'true');
            setTimeout(() => {
                showWelcomeMessage();
            }, 1000);
        }
    }
    
    function showWelcomeMessage() {
        const welcomeModal = $(`
            <div class="welcome-overlay" style="
                position: fixed;
                top: 0;
                left: 0;
                right: 0;
                bottom: 0;
                background: rgba(0, 0, 0, 0.5);
                backdrop-filter: blur(8px);
                z-index: 10000;
                display: flex;
                align-items: center;
                justify-content: center;
            ">
                <div class="welcome-modal" style="
                    background: linear-gradient(135deg, #FFFFFF 0%, #F8FAFC 100%);
                    border-radius: 24px;
                    padding: 3rem;
                    max-width: 500px;
                    text-align: center;
                    box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25);
                    animation: slideUp 0.5s ease-out;
                ">
                    <h2 style="color: #1E293B; margin-bottom: 1rem;">🎉 Welcome to Task Manager!</h2>
                    <p style="color: #64748B; margin-bottom: 2rem;">A modern, sleek way to manage your tasks and stay productive.</p>
                    <button class="btn btn-google welcome-close">Get Started</button>
                </div>
            </div>
        `);
        
        $('body').append(welcomeModal);
        
        $('.welcome-close').on('click', () => {
            welcomeModal.css({
                'opacity': '0',
                'transform': 'scale(0.95)'
            });
            setTimeout(() => {
                welcomeModal.remove();
            }, 300);
        });
    }
    
    function initializeAccessibility() {
        // Enhanced keyboard navigation
        $(document).on('keydown', function(e) {
            if (e.key === 'Tab') {
                $('*:focus').addClass('keyboard-focused');
            }
        });
        
        $(document).on('mousedown', function() {
            $('.keyboard-focused').removeClass('keyboard-focused');
        });
        
        // Skip to content link
        if (!$('#skip-to-content').length) {
            $('body').prepend(`
                <a href="#main-content" id="skip-to-content" style="
                    position: absolute;
                    top: -40px;
                    left: 6px;
                    background: #3B82F6;
                    color: white;
                    padding: 8px;
                    text-decoration: none;
                    border-radius: 4px;
                    z-index: 10001;
                ">Skip to content</a>
            `);
            
            $('#skip-to-content').on('focus', function() {
                $(this).css('top', '6px');
            }).on('blur', function() {
                $(this).css('top', '-40px');
            });
        }
    }
    
    // Utility functions
    function debounce(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func(...args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    }
    
    // Add custom CSS for animations
    const customStyles = `
        <style>
            @keyframes slideUp {
                from {
                    opacity: 0;
                    transform: translateY(30px);
                }
                to {
                    opacity: 1;
                    transform: translateY(0);
                }
            }
            
            .ripple {
                position: absolute;
                border-radius: 50%;
                background: rgba(255, 255, 255, 0.6);
                transform: scale(0);
                animation: ripple-animation 0.6s linear;
                pointer-events: none;
            }
            
            @keyframes ripple-animation {
                to {
                    transform: scale(4);
                    opacity: 0;
                }
            }
            
            .completed-animation {
                animation: task-complete 0.6s ease-out;
            }
            
            @keyframes task-complete {
                0% { transform: scale(1); }
                50% { transform: scale(1.05); background: linear-gradient(135deg, #F0FDF4, #DCFCE7); }
                100% { transform: scale(1); }
            }
            
            .keyboard-focused {
                outline: 3px solid #3B82F6 !important;
                outline-offset: 2px !important;
            }
            
            .focused {
                position: relative;
                z-index: 1;
            }
            
            .has-content {
                border-color: #10B981 !important;
            }
            
            .active-search .search-icon {
                color: #3B82F6 !important;
                transform: scale(1.1);
            }
        </style>
    `;
    
    $('head').append(customStyles);
    
    // Simple Task Form Setup
    function setupSimpleTaskForm() {
        // Enhanced input focus effects
        $('.form-input, .form-select, .form-textarea').on('focus', function() {
            $(this).closest('.form-field').addClass('focused');
        }).on('blur', function() {
            $(this).closest('.form-field').removeClass('focused');
        });
        
        // Form validation
        $('.compact-task-form').on('submit', function(e) {
            const title = $('#taskTitle').val().trim();
            
            if (!title) {
                e.preventDefault();
                $('#taskTitle').focus().addClass('error');
                
                setTimeout(() => {
                    $('#taskTitle').removeClass('error');
                }, 2000);
                
                return false;
            }
            
            // Success feedback
            $('.btn-create').html('<i class="fas fa-spinner fa-spin"></i> Creating...');
        });
        
        // Auto-remove error state on input
        $('.form-input').on('input', function() {
            $(this).removeClass('error');
        });
        
        console.log('✅ Simple Task Form initialized successfully!');
    }
    
    // Performance optimization
    $(window).on('scroll', debounce(() => {
        // Add scroll-based animations here if needed
    }, 16));
    
    // Initialize tooltips for modern UX
    $('[title]').tooltip({
        trigger: 'hover focus',
        container: 'body',
        template: '<div class="tooltip" role="tooltip"><div class="tooltip-arrow"></div><div class="tooltip-inner" style="background: #1E293B; border-radius: 8px; font-size: 0.875rem;"></div></div>'
    });
    
    console.log('🎨 Modern Task Manager theme initialized successfully!');
});
