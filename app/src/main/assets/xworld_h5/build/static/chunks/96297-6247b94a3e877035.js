"use strict";(self.webpackChunk_N_E=self.webpackChunk_N_E||[]).push([[96297],{88078:function(t,e,n){n.d(e,{Z:function(){return E}});var r=n(63366),o=n(87462),i=n(67294),a=n(90512),u=n(70917),c=n(94780);function s(t){return String(t).match(/[\d.\-+]*\s*(.*)/)[1]||""}function l(t){return parseFloat(t)}var d=n(41796),f=n(58271),h=n(33616),m=n(1588),v=n(27621);function p(t){return(0,v.Z)("MuiSkeleton",t)}(0,m.Z)("MuiSkeleton",["root","text","rectangular","rounded","circular","pulse","wave","withChildren","fitContent","heightAuto"]);var w=n(85893);const g=["animation","className","component","height","style","variant","width"];let Z,b,y,k,C=t=>t;const M=(0,u.F4)(Z||(Z=C`
  0% {
    opacity: 1;
  }

  50% {
    opacity: 0.4;
  }

  100% {
    opacity: 1;
  }
`)),S=(0,u.F4)(b||(b=C`
  0% {
    transform: translateX(-100%);
  }

  50% {
    /* +0.5s of delay between each loop */
    transform: translateX(100%);
  }

  100% {
    transform: translateX(100%);
  }
`)),R=(0,f.ZP)("span",{name:"MuiSkeleton",slot:"Root",overridesResolver:(t,e)=>{const{ownerState:n}=t;return[e.root,e[n.variant],!1!==n.animation&&e[n.animation],n.hasChildren&&e.withChildren,n.hasChildren&&!n.width&&e.fitContent,n.hasChildren&&!n.height&&e.heightAuto]}})((({theme:t,ownerState:e})=>{const n=s(t.shape.borderRadius)||"px",r=l(t.shape.borderRadius);return(0,o.Z)({display:"block",backgroundColor:t.vars?t.vars.palette.Skeleton.bg:(0,d.Fq)(t.palette.text.primary,"light"===t.palette.mode?.11:.13),height:"1.2em"},"text"===e.variant&&{marginTop:0,marginBottom:0,height:"auto",transformOrigin:"0 55%",transform:"scale(1, 0.60)",borderRadius:`${r}${n}/${Math.round(r/.6*10)/10}${n}`,"&:empty:before":{content:'"\\00a0"'}},"circular"===e.variant&&{borderRadius:"50%"},"rounded"===e.variant&&{borderRadius:(t.vars||t).shape.borderRadius},e.hasChildren&&{"& > *":{visibility:"hidden"}},e.hasChildren&&!e.width&&{maxWidth:"fit-content"},e.hasChildren&&!e.height&&{height:"auto"})}),(({ownerState:t})=>"pulse"===t.animation&&(0,u.iv)(y||(y=C`
      animation: ${0} 2s ease-in-out 0.5s infinite;
    `),M)),(({ownerState:t,theme:e})=>"wave"===t.animation&&(0,u.iv)(k||(k=C`
      position: relative;
      overflow: hidden;

      /* Fix bug in Safari https://bugs.webkit.org/show_bug.cgi?id=68196 */
      -webkit-mask-image: -webkit-radial-gradient(white, black);

      &::after {
        animation: ${0} 2s linear 0.5s infinite;
        background: linear-gradient(
          90deg,
          transparent,
          ${0},
          transparent
        );
        content: '';
        position: absolute;
        transform: translateX(-100%); /* Avoid flash during server-side hydration */
        bottom: 0;
        left: 0;
        right: 0;
        top: 0;
      }
    `),S,(e.vars||e).palette.action.hover)));var E=i.forwardRef((function(t,e){const n=(0,h.Z)({props:t,name:"MuiSkeleton"}),{animation:i="pulse",className:u,component:s="span",height:l,style:d,variant:f="text",width:m}=n,v=(0,r.Z)(n,g),Z=(0,o.Z)({},n,{animation:i,component:s,variant:f,hasChildren:Boolean(v.children)}),b=(t=>{const{classes:e,variant:n,animation:r,hasChildren:o,width:i,height:a}=t,u={root:["root",n,r,o&&"withChildren",o&&!i&&"fitContent",o&&!a&&"heightAuto"]};return(0,c.Z)(u,p,e)})(Z);return(0,w.jsx)(R,(0,o.Z)({as:s,ref:e,className:(0,a.Z)(b.root,u),ownerState:Z},v,{style:(0,o.Z)({width:m,height:l},d)}))}))},98396:function(t,e,n){var r;n.d(e,{Z:function(){return d}});var o=n(67294),i=n(34168),a=n(20539),u=n(58974);function c(t,e,n,r,i){const[a,c]=o.useState((()=>i&&n?n(t).matches:r?r(t).matches:e));return(0,u.Z)((()=>{let e=!0;if(!n)return;const r=n(t),o=()=>{e&&c(r.matches)};return o(),r.addListener(o),()=>{e=!1,r.removeListener(o)}}),[t,n]),a}const s=(r||(r=n.t(o,2))).useSyncExternalStore;function l(t,e,n,r,i){const a=o.useCallback((()=>e),[e]),u=o.useMemo((()=>{if(i&&n)return()=>n(t).matches;if(null!==r){const{matches:e}=r(t);return()=>e}return a}),[a,t,r,i,n]),[c,l]=o.useMemo((()=>{if(null===n)return[a,()=>()=>{}];const e=n(t);return[()=>e.matches,t=>(e.addListener(t),()=>{e.removeListener(t)})]}),[a,n,t]);return s(l,c,u)}function d(t,e={}){const n=(0,i.Z)(),r="undefined"!==typeof window&&"undefined"!==typeof window.matchMedia,{defaultMatches:o=!1,matchMedia:u=(r?window.matchMedia:null),ssrMatchMedia:d=null,noSsr:f=!1}=(0,a.Z)({name:"MuiUseMediaQuery",props:e,theme:n});let h="function"===typeof t?t(n):t;h=h.replace(/^@media( ?)/m,"");return(void 0!==s?l:c)(h,o,u,d,f)}},3930:function(t,e,n){var r=n(67294);e.Z=function(t){var e=(0,r.useRef)(t);return e.current=t,e}},27347:function(t,e,n){var r=n(97582),o=n(67294),i=n(45210);e.Z=function(t){var e=(0,o.useRef)(0),n=(0,r.__read)((0,o.useState)(t),2),a=n[0],u=n[1],c=(0,o.useCallback)((function(t){cancelAnimationFrame(e.current),e.current=requestAnimationFrame((function(){u(t)}))}),[]);return(0,i.Z)((function(){cancelAnimationFrame(e.current)})),[a,c]}},13690:function(t,e,n){var r=n(97582),o=n(27347),i=n(3930),a=n(48002),u=n(59682);e.Z=function(t,e){void 0===e&&(e=function(){return!0});var n=(0,r.__read)((0,o.Z)(),2),c=n[0],s=n[1],l=(0,i.Z)(e);return(0,u.Z)((function(){var e=(0,a.n)(t,document);if(e){var n=function(){var t;t=e===document?document.scrollingElement?{left:document.scrollingElement.scrollLeft,top:document.scrollingElement.scrollTop}:{left:Math.max(window.pageXOffset,document.documentElement.scrollLeft,document.body.scrollLeft),top:Math.max(window.pageYOffset,document.documentElement.scrollTop,document.body.scrollTop)}:{left:e.scrollLeft,top:e.scrollTop},l.current(t)&&s(t)};return n(),e.addEventListener("scroll",n),function(){e.removeEventListener("scroll",n)}}}),[],t),c}},45210:function(t,e,n){var r=n(67294),o=n(3930),i=n(92770),a=n(31663);e.Z=function(t){a.Z&&((0,i.mf)(t)||console.error("useUnmount expected parameter is a function, got ".concat(typeof t)));var e=(0,o.Z)(t);(0,r.useEffect)((function(){return function(){e.current()}}),[])}},40351:function(t,e,n){var r=n(67294),o=n(45210),i=n(8224),a=n(48002);e.Z=function(t){return function(e,n,u){var c=(0,r.useRef)(!1),s=(0,r.useRef)([]),l=(0,r.useRef)([]),d=(0,r.useRef)();t((function(){var t,r=(Array.isArray(u)?u:[u]).map((function(t){return(0,a.n)(t)}));if(!c.current)return c.current=!0,s.current=r,l.current=n,void(d.current=e());r.length===s.current.length&&(0,i.Z)(r,s.current)&&(0,i.Z)(n,l.current)||(null===(t=d.current)||void 0===t||t.call(d),s.current=r,l.current=n,d.current=e())})),(0,o.Z)((function(){var t;null===(t=d.current)||void 0===t||t.call(d),c.current=!1}))}}},8224:function(t,e,n){function r(t,e){if(t===e)return!0;for(var n=0;n<t.length;n++)if(!Object.is(t[n],e[n]))return!1;return!0}n.d(e,{Z:function(){return r}})},48002:function(t,e,n){n.d(e,{n:function(){return i}});var r=n(92770),o=n(52982);function i(t,e){if(o.Z)return t?(0,r.mf)(t)?t():"current"in t?t.current:t:e}},52982:function(t,e){var n=!("undefined"===typeof window||!window.document||!window.document.createElement);e.Z=n},59682:function(t,e,n){var r=n(67294),o=(0,n(40351).Z)(r.useEffect);e.Z=o}}]);