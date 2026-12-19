// @ts-check
import { defineConfig } from 'astro/config';
import starlight from '@astrojs/starlight';


// https://astro.build/config
const site = 'https://kore-3j8.pages.dev';

export default defineConfig({
	site,
	integrations: [
		starlight({
      title: 'Kore',
			defaultLocale :'en',
			social: [{ icon: 'github', label: 'GitHub', href: 'https://github.com/dev778g-me/Kore' }],
      customCss: [
       './src/custom.css',
      ],
      head: [
        {
          tag: 'link',
          attrs: {
            rel: 'preload',
            href: '/fonts/outfit-latin.woff2',
            as: 'font',
            type: 'font/woff2',
            crossorigin: 'anonymous',
          },
        },
        { tag: 'meta', attrs: { property: 'og:type', content: 'website' } },
        { tag: 'meta', attrs: { property: 'og:image', content: `${site}/og-image.png` } },
        { tag: 'meta', attrs: { property: 'og:image:type', content: 'image/png' } },
        { tag: 'meta', attrs: { property: 'og:image:width', content: '1200' } },
        { tag: 'meta', attrs: { property: 'og:image:height', content: '630' } },
        { tag: 'meta', attrs: { property: 'og:image:alt', content: 'Kore: Build your own Compose Multiplatform design system.' } },
        { tag: 'meta', attrs: { name: 'twitter:card', content: 'summary_large_image' } },
        { tag: 'meta', attrs: { name: 'twitter:image', content: `${site}/og-image.png` } },
        { tag: 'meta', attrs: { name: 'twitter:image:alt', content: 'Kore: Build your own Compose Multiplatform design system.' } },
      ],
      components: {
        Head: './src/components/Head.astro',
        Header: './src/components/Header.astro',
        SiteTitle: './src/components/SiteTitle.astro',
        Sidebar: './src/components/DocsSidebar.astro',
        PageTitle: './src/components/PageTitle.astro',
        Footer: './src/components/Footer.astro',
        ThemeSelect: './src/components/ThemeToggle.astro',
        ThemeProvider: './src/components/ThemeProvider.astro',
        SocialIcons: './src/components/SocialIcons.astro',
      },
      sidebar: [
				{
					label: 'Getting Started',
					items: [
						{ label: 'Overview', slug: 'getting-started/overview' },
						{ label: 'Installation', slug: 'getting-started/installation' },
						{ label: 'Quickstart', slug: 'getting-started/quickstart' },
					],
				},
				{
					label: 'Components',
					items: [
						{
							label: 'Inputs & Controls',
							items: [
								{ label: 'Buttons', slug: 'components/buttons' },
								{ label: 'Icon Buttons', slug: 'components/icon-buttons' },
								{ label: 'Checkbox', slug: 'components/checkbox' },
								{ label: 'Dropdown', slug: 'components/dropdown' },
								{ label: 'Radio Button', slug: 'components/radio-button' },
								{ label: 'Switch', slug: 'components/switch' },
								{ label: 'Slider', slug: 'components/slider' },
								{ label: 'Text Field', slug: 'components/text-field' },
								{ label: 'Select', slug: 'components/select' },
								{ label: 'Segmented Button', slug: 'components/segmented-button' },
								{ label: 'Filter Chip', slug: 'components/filter-chip' },
								{ label: 'Link Text', slug: 'components/link-button' },
								{ label: 'Floating Action Button', slug: 'components/floating-action-button' },
								{ label: 'Split Floating Action Button', slug: 'components/split-floating-action-button' },
								{ label: 'Button Group', slug: 'components/button-group' },
							],
						},
						{
							label: 'Feedback & Indicators',
							items: [
								{ label: 'Badge', slug: 'components/badge' },
								{ label: 'Dialog', slug: 'components/dialog' },
								{ label: 'Loading Indicator', slug: 'components/loading-indicator' },
								{ label: 'Progress Indicator', slug: 'components/progress-indicator' },
								{ label: 'Skeleton', slug: 'components/skeleton' },
								{ label: 'Shimmer', slug: 'components/shimmer' },
								{ label: 'Tooltip', slug: 'components/tooltip' },
								{ label: 'PopOver', slug: 'components/popover' },
								{ label: 'Snackbar', slug: 'components/snackbar' },
							],
						},
						{
							label: 'Data Display',
							items: [
								{ label: 'Accordion', slug: 'components/accordion' },
								{ label: 'Card', slug: 'components/card' },
								{ label: 'ListTile', slug: 'components/list-tile' },
								{ label: 'Stepper', slug: 'components/stepper' },
								{ label: 'Avatar', slug: 'components/avatar' },
								{ label: 'Action Chip', slug: 'components/action-chip' },
								{ label: 'Carousel', slug: 'components/carousel' },
							],
						},
						{
							label: 'Navigation',
							items: [
								{ label: 'Appbar', slug: 'components/appbar' },
								{ label: 'Navigation Bar', slug: 'components/navigation-bar' },
								{ label: 'Page Indicator', slug: 'components/page-indicator' },
							],
						},
						{
							label: 'Foundation',
							items: [
								{ label: 'Shapes', slug: 'components/shapes' },
								{ label: 'Sizes', slug: 'components/sizes' },
								{ label: 'Motion', slug: 'components/motion' },
								{ label: 'Indication', slug: 'components/indication' },
								{ label: 'Separators', slug: 'components/separator' },
								{ label: 'Stack', slug: 'components/stack' },
							],
						},
						{
							label: 'Extensions',
							items: [
								{ label: 'Colors', slug: 'components/colors' },
								{ label: 'Modifiers', slug: 'components/modifiers' },
								{ label: 'Typography', slug: 'components/typography' },
							],
						},
					],
				},

			],
		}),
	],
});
