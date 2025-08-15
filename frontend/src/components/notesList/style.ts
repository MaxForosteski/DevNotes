import styled from "styled-components";

export const NotesListContainer = styled.div`
    padding-left:8rem;
    padding-right:8rem;
    padding-top:3rem;
    padding-bottom:3rem;
`;

export const NotesListTitleContainer = styled.div`
    display:flex;
    align-items:center;
    width: 100%;
`;

export const NotesListTitleText = styled.h1`
    width:80%;
    font-size:3.5rem;
`;

export const NotesListActionContainer = styled.div`
    width:20%;
`;

export const NotesListActionNew = styled.div`
    width:11rem;
    display:flex;
    justify-content:space-evenly;
    align-items:center;
    padding:8px;
    border-radius:10px;
    background-color:var(--background-primary);
`;

export const NotesListActionNewText = styled.div`
    font-size:1.6em;
    font-weight:600;
    display:flex;
    justify-content:center;
    align-items:center;
`

export const NotesListPlusIcon = styled.div`
    font-size:2rem;
    display:flex;
    align-items:center;
    justify-content:center;
`;

export const NotesListWrapper = styled.div`
    display: grid;
    grid-template-columns: repeat(4,1fr);
    gap:20px;
    padding:20px;
`;

export const NotesListCard = styled.div`
    background-color: white;
    border-radius:10px;
    padding:0.5em;
`;

export const NotesListCardTitle = styled.div`
    margin:0;
`;

export const NotesListCardtitleText = styled.p`
    font-size:2rem;
    font-weight:600;
    margin:0;
    color: black;
`;

export const NotesListCardContent = styled.div`
    display:flex;
    padding:10px;
`;

export const NotesListCardContentText = styled.p`
    font-size:1.2rem;
    color:black;
`;

export const NotesListCardLanguage = styled.div`
    display:flex;
`;

export const NotesListCardLanguageText = styled.p`
    font-size:1.4rem;
    margin:0;
    color:black;
`;