window.addEventListener('load', function () {
    //로그인 버튼 불러오기
    let loginBtn = document.querySelector('#login')

    loginBtn.addEventListener('click', function () {
        //아이디, 패스워드 입력 값 가져오기
        let id = document.querySelector('#id')
        let pw = document.querySelector('#pw')
        //아이디 비밀번호 둘다 공백이면
        if (id.value.trim() == '' && pw.value.trim() == '') {

            const div1 = document.createElement('div')
            div1.id = 'color'//id 태그 생성
            div1.innerText = '아이디를 입력해주세요.'
            document.body.appendChild(div1)

        }//아이디는 공백이 아니고 비밀번호는 공백이면
        else if (id.value.trim() != '' && pw.value.trim() == '') {

            const div2 = document.createElement('div')
            div2.id = 'color'
            div2.innerText = '비밀번호를 입력해주세요.'
            document.body.appendChild(div2)

        }
        else {//둘다 공백이 아니면 아무 것도 띄우지 않기
            const div3 = document.createElement('div')
            div3.innerText = ''
            document.body.appendChild(div3)
        }
    })

})

//퀴즈2
window.addEventListener('load', function () {
    //확인 버튼 불러오기
    let checkBtn = document.querySelector('#check')

    //클릭시
    checkBtn.addEventListener('click', function () {

        //아이디 quiz2 영역에서 아이디 select 인 부분에서 
        let quiz2 = document.querySelector('#quiz2')
        let pizzaSelect = quiz2.querySelector('#select')
        console.log(pizzaSelect.value)

        //웹 페이지에서 선택한 값 콘솔에 띄우기
        let size_radio = quiz2.querySelector('[name="size_radio"]:checked')
        //위와 같음
        let edge_radio = quiz2.querySelector('[name="edge_radio"]:checked')
        //위와 같음
        let topping_radio = quiz2.querySelector('[name="topping_radio"]:checked')

        //최종가격 출력
        console.log(
            Number(size_radio.value) +
            Number(edge_radio.value) +
            Number(topping_radio.value), '원'
        )

    })

})

//퀴즈3
window.addEventListener('load', function () {

    //값 불러오기
    let order = document.querySelector('#order')
    let delivery = document.querySelector('#delivery')
    let order1 = document.querySelector('#order1')
    let delivery1 = document.querySelector('#delivery1')

    //name 속성이 same인 요소 찾기
    let same = document.querySelector('[name="same"]')//gpt 도움
    same.addEventListener('change', function () {
        if (this.checked) {//gpt 도움, 체크인 경우
            //배송정보에 주문 정보를 복사 해라
            delivery.value = order.value
            delivery1.value = order1.value
        } else {//아닌 경우, 공백으로 만들기
            delivery.value = ''
            delivery1.value = ''
        }
    })
})
// 문제4
// 인기상품순, 낮은가격순, 높은가격순, 신상품순 메뉴에서
// 클릭한 것만 굵은 글씨로 유지
window.addEventListener('load', function () {
    let divBtn = document.querySelector('#i_4')
    //클릭시
    divBtn.addEventListener('click', function (evt) {
        //p태그 전부 가져오기(all로)
        let plist = document.querySelectorAll('p')

        // gpt 도움, 클릭한 요소가 p 태그인지 확인
        // tagName은 항상 대문자로 비교해야 함
        if (evt.target.tagName === 'P') {

            // 클릭한 p 태그의 글자를 굵게 변경
            evt.target.style.fontWeight = 'bold'
        }


    })
})
// 문제5
// 썸네일이 있는 쇼핑몰
// 썸네일에 마우스 올리면 
// 썸네일의 이미지를 오른쪽에 크게 보여준다
window.addEventListener('load', function () {

    let rip = document.querySelector('#rip')
    //마우스 올렸을 때 동작(클릭 아님)
    rip.addEventListener('mouseover', function () {
        // 마우스가 rip 요소 위에 올라왔을 때 실행
        rip.addEventListener('mouseenter', function () {

            // 요소 크기를 1.2배로 확대
            rip.style.transform = 'scale(1.2)'
        })
        // 마우스가 rip 요소에서 벗어났을 때 실행
        rip.addEventListener('mouseleave', function () {

            // 요소 크기를 원래 크기(1배)로 복구
            rip.style.transform = 'scale(1)'
        })

    })

})
//문제6
//할일 목록 관리 시스템
//할일 적는 input 추가 버튼
//6-1, 추가 버튼을 누르면
//체크박스와 할일이 하단에 추가됨
//6-2 개별 삭제 버튼이 있고
//삭제 버튼 클릭 시 그 줄이 지워짐
//6-3 전체 선택 checkbox가 있고
//전체 선택 체크 시 모든 checkbox 체크
//전체 선택 해제 시 모든 checkbox 체크 해제
//6-4 전체 선택 후 하나라도 해제되먄 전체선택도 해제
//모든 항목이 체크 되어 있다면 전체 선택도 체크
//6-5 선택 삭제 버튼 클릭 시 선택된 내용만 삭제
document.addEventListener('DOMContentLoaded', function () {

    let input_btn = document.querySelector('.input_btn')
    let quiz6 = document.querySelector('#quiz6')
    let daily_btn = document.querySelector('.daily_btn')
    // 전체 선택 버튼을 미리 가져옵니다 (HTML에 해당 id나 class가 있어야 함)
    let all_btn = document.querySelector('#all_btn')

    // 추가 버튼 클릭
    daily_btn.addEventListener('click', function () {

        // 1. 묶음 div 생성
        let item = document.createElement('div')
        item.classList.add('item')

        // 2. 체크박스 생성
        let daily_check = document.createElement('input')
        daily_check.type = 'checkbox'
        daily_check.className = 'daily_check'

        // 3. 텍스트 표시
        let text = document.createElement('span')
        text.innerText = " " + input_btn.value + " "

        // 4. 삭제 버튼 생성
        let delete_btn = document.createElement('input')
        delete_btn.type = 'button'
        delete_btn.value = '삭제'
        delete_btn.classList.add('clear')

        // 삭제 버튼 클릭 시 동작
        delete_btn.addEventListener('click', function () {
            // 체크박스가 선택된 경우에만 삭제
            if (daily_check.checked) {
                item.remove()
            }
        })

        // 5. 요소 조립 및 화면에 추가
        item.appendChild(daily_check)
        item.appendChild(text)
        item.appendChild(delete_btn)
        quiz6.appendChild(item)

        // 추가 후 입력창 비우기
        input_btn.value = ""
    })

    // 6-3, 전체선택 체크박스
    if (all_btn) {
        all_btn.addEventListener('click', function () {
            // 클릭 시점에 존재하는 모든 .daily_check 요소들을 가져옴
            let daily_checks = document.querySelectorAll('.daily_check')

            daily_checks.forEach(function (checkbox) {
                // 전체 선택 버튼의 체크 상태를 개별 체크박스에 대입(=)
                checkbox.checked = all_btn.checked
            })
        })
    }
})


